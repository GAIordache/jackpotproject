package com.sporty.jackpot.service;

import com.sporty.jackpot.model.Bet;
import com.sporty.jackpot.model.Jackpot;
import com.sporty.jackpot.repository.BetRepository;
import com.sporty.jackpot.service.dto.*;
import com.sporty.jackpot.service.mapper.BetMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.LockModeType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Comparator;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Service Implementation for managing {@link com.sporty.jackpot.model.Bet}.
 */
@Service
@Transactional
public class BetService {

    private static final Logger LOG = LoggerFactory.getLogger(BetService.class);

    private final BetRepository betRepository;

    private final BetMapper betMapper;

    private final JackpotService jackpotService;

    private final JackpotRewardService jackpotRewardService;

    private final JackpotRewardConfigService jackpotRewardConfigService;

    public BetService(BetRepository betRepository, BetMapper betMapper, JackpotService jackpotService,
                      JackpotRewardService jackpotRewardService, JackpotRewardConfigService jackpotRewardConfigService) {
        this.betRepository = betRepository;
        this.betMapper = betMapper;
        this.jackpotService = jackpotService;
        this.jackpotRewardService = jackpotRewardService;
        this.jackpotRewardConfigService = jackpotRewardConfigService;
    }

    /**
     * Save a bet.
     *
     * @param betDTO the entity to save.
     * @return the persisted entity.
     */
    public BetDTO save(BetDTO betDTO) {
        LOG.debug("Request to save Bet : {}", betDTO);
        Bet bet = betMapper.toEntity(betDTO);
        bet = betRepository.save(bet);
        return betMapper.toDto(bet);
    }

    /**
     * Update a bet.
     *
     * @param betDTO the entity to save.
     * @return the persisted entity.
     */
    public BetDTO update(BetDTO betDTO) {
        LOG.debug("Request to update Bet : {}", betDTO);
        Bet bet = betMapper.toEntity(betDTO);
        bet = betRepository.save(bet);
        return betMapper.toDto(bet);
    }

    /**
     * Partially update a bet.
     *
     * @param betDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<BetDTO> partialUpdate(BetDTO betDTO) {
        LOG.debug("Request to partially update Bet : {}", betDTO);

        return betRepository
            .findById(betDTO.getId())
            .map(existingBet -> {
                betMapper.partialUpdate(existingBet, betDTO);

                return existingBet;
            })
            .map(betRepository::save)
            .map(betMapper::toDto);
    }

    /**
     * Get one bet by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<BetDTO> findOne(Long id) {
        LOG.debug("Request to get Bet : {}", id);
        return betRepository.findById(id).map(betMapper::toDto);
    }

    /**
     * Delete the bet by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Bet : {}", id);
        betRepository.deleteById(id);
    }

    /**
     * Evaluate if bet is a winning bet.
     *
     * @param betId
     * @return JackpotRewardDTO
     */
    @Transactional
    public JackpotRewardDTO evaluateBetForReward(Long betId) {

        BetDTO bet = findOne(betId)
                .orElseThrow(() -> new EntityNotFoundException("Bet not found"));

        JackpotDTO jackpot = jackpotService.findOneForUpdate(
                bet.getJackpot().getId());
        // TODO think about logic for checking or making sure Jackpot exists same for jackpotrewardconfig

        JackpotRewardConfigDTO jackpotRewardConfig = jackpotRewardConfigService.findOne(jackpot.getJackpotRewardConfig().getId()).get();

        double winChance = calculateWinChance(
                jackpot.getCurrentJackpotAmount(),
                jackpotRewardConfig);

        boolean isWinner = isWinner(winChance);

        if (!isWinner) {
            return null;
        }

        // Reward amount is the current jackpot pool
        double rewardAmount = jackpot.getCurrentJackpotAmount();

        JackpotRewardDTO reward = new JackpotRewardDTO();
        reward.setBetId(bet.getId());
        reward.setUser(bet.getUser());
        reward.setJackpotId(jackpot.getId());
        reward.setJackpotRewardAmount(rewardAmount);
        reward.setCreatedAtDate(Instant.now());

        JackpotRewardDTO savedReward = jackpotRewardService.save(reward);

        // Reset jackpot after payout
        jackpot.setCurrentJackpotAmount(
                jackpot.getInitialPoolValue());

        jackpotService.update(jackpot);

        return savedReward;
    }

    private double calculateWinChance(
            Double currentPoolAmount,
            JackpotRewardConfigDTO config) {

        if (config == null) {
            throw new IllegalStateException("Reward config missing");
        }

        switch (config.getType()) {

            case FIXED:
                return getFixedChance(config);

            case VARIABLE:
                return getVariableChance(
                        currentPoolAmount,
                        config);

            default:
                throw new UnsupportedOperationException(
                        "Unsupported config type: " + config.getType());
        }
    }

    private double getFixedChance(
            JackpotRewardConfigDTO config) {

        return config.getRewardPercentageCurrentAmountTuples()
                .stream()
                .findFirst()
                .map(RewardPercentageCurrentAmountTupleDTO::getPercentage)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Fixed configuration requires one percentage"));
    }

    private double getVariableChance(
            Double currentPoolAmount,
            JackpotRewardConfigDTO config) {

        return config.getRewardPercentageCurrentAmountTuples()
                .stream()
                .sorted(Comparator.comparing(
                        RewardPercentageCurrentAmountTupleDTO::getAmount))
                .filter(tuple ->
                        currentPoolAmount >= tuple.getAmount())
                .reduce((first, second) -> second)
                .map(RewardPercentageCurrentAmountTupleDTO::getPercentage)
                .orElse(0.0);
    }

    private boolean isWinner(double percentageChance) {
        double chance = Math.random();
        LOG.info("chance = " + chance);
        LOG.info("percentageChance = " + percentageChance);
        return chance < (percentageChance / 100.0);
    }
}
