package com.sporty.jackpot.kafka;

import com.sporty.jackpot.model.enumeration.ConfigurationType;
import com.sporty.jackpot.service.JackpotContributionConfigService;
import com.sporty.jackpot.service.JackpotContributionService;
import com.sporty.jackpot.service.JackpotService;
import com.sporty.jackpot.service.dto.ContributionPercentageCurrentAmountTupleDTO;
import com.sporty.jackpot.service.dto.JackpotContributionConfigDTO;
import com.sporty.jackpot.service.dto.JackpotContributionDTO;
import com.sporty.jackpot.service.dto.JackpotDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Component
public class BetKafkaConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(BetKafkaConsumer.class);

    private final JackpotService jackpotService;

    private final JackpotContributionConfigService jackpotContributionConfigService;

    private final JackpotContributionService jackpotContributionService;

    public BetKafkaConsumer(JackpotService jackpotService,
                            JackpotContributionConfigService jackpotContributionConfigService,
                            JackpotContributionService jackpotContributionService) {
        this.jackpotService = jackpotService;
        this.jackpotContributionConfigService = jackpotContributionConfigService;
        this.jackpotContributionService = jackpotContributionService;
        LOG.info("******** Kafka Consumer Created ********");
    }

    @KafkaListener(
            topics = "jackpot-bets",
            groupId = "jackpot-service"
    )
    public void consume(BetKafkaMessage bet) {

        LOG.info("Received bet from Kafka:");
        LOG.info("Bet ID: " + bet.getBetId());
        LOG.info("User ID: " + bet.getUserId());
        LOG.info("Jackpot ID: " + bet.getJackpotId());
        LOG.info("Amount: " + bet.getBetAmount());

        // TODO these checks maybe can be avoided with validations/limitations on DB + DTOS
        if (bet.getBetAmount() == null || bet.getBetAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Bet amount must be greater than 0. Received: " + bet.getBetAmount()
            );
        }
        JackpotDTO jackpot = jackpotService.findOne(bet.getJackpotId())
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Jackpot not found: " + bet.getJackpotId()));

        JackpotContributionConfigDTO jackpotConfigRef =
                jackpot.getJackpotContributionConfig();

        if (jackpotConfigRef == null) {
            throw new IllegalStateException(
                    "No contribution config linked to jackpot " + jackpot.getId());
        }

        JackpotContributionConfigDTO config =
                jackpotContributionConfigService.findOne(jackpotConfigRef.getId())
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "Contribution config not found: "
                                                + jackpotConfigRef.getId()));
        JackpotContributionDTO contributionDTO = calculateJackpotContribution(bet, jackpot, config);
        LOG.info("contribution = " + contributionDTO);
        jackpotContributionService.save(contributionDTO);
        Double jackpotAmountAfterContribution = jackpot.getCurrentJackpotAmount() + contributionDTO.getContributionAmount();
        jackpot.setCurrentJackpotAmount(jackpotAmountAfterContribution);
        jackpotService.update(jackpot);
    }

    private JackpotContributionDTO calculateJackpotContribution(BetKafkaMessage bet, JackpotDTO jackpot, JackpotContributionConfigDTO config) {

        Double contributionAmount = 0.0;
        Double jackpotCurrentPool = jackpot.getCurrentJackpotAmount();
        if (config.getType().equals(ConfigurationType.FIXED)) {
            contributionAmount = bet.getBetAmount() * config.getContributionPercentageCurrentAmountTuples().get(0).getPercentage() / 100;
        } else if (config.getType().equals(ConfigurationType.VARIABLE)) {
            List<ContributionPercentageCurrentAmountTupleDTO> tuples =
                    config.getContributionPercentageCurrentAmountTuples();
            if (tuples == null || tuples.isEmpty()) {
                throw new IllegalStateException(
                        "No contribution tuples configured for VARIABLE contribution type");
            }

            tuples.sort(
                    Comparator.comparing(
                            ContributionPercentageCurrentAmountTupleDTO::getAmount));

            ContributionPercentageCurrentAmountTupleDTO selectedTuple = null;

            for (ContributionPercentageCurrentAmountTupleDTO tuple : tuples) {
                if (jackpotCurrentPool >= tuple.getAmount()) {
                    selectedTuple = tuple;
                } else {
                    break;
                }
            }

            //TODO this needs to be somehow checked when the configs are created also so we do not need to check it here
            if (selectedTuple == null) {
                throw new IllegalStateException(
                        "Current jackpot pool "
                                + jackpotCurrentPool
                                + " is below the minimum configured threshold");
            }
            contributionAmount =
                    bet.getBetAmount() * selectedTuple.getPercentage() / 100;
        }

        JackpotContributionDTO contributionDTO = new JackpotContributionDTO();
        contributionDTO.setBetId(bet.getBetId());
        contributionDTO.setUser(bet.getUserId());
        contributionDTO.setJackpotId(bet.getJackpotId());
        contributionDTO.setStakeAmount(bet.getBetAmount());
        contributionDTO.setContributionAmount(contributionAmount);
        contributionDTO.setCurrentJackpotAmount(jackpot.getCurrentJackpotAmount());
        contributionDTO.setCreatedAtDate(Instant.now());
        return contributionDTO;
    }
}