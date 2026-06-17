package com.sporty.jackpot.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BetKafkaProducer {

    private static final String TOPIC = "jackpot-bets";

    private final KafkaTemplate<String, BetKafkaMessage> kafkaTemplate;

    public BetKafkaProducer(
            KafkaTemplate<String, BetKafkaMessage> kafkaTemplate
    ) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void publishBet(BetKafkaMessage bet) {

        kafkaTemplate.send(
                TOPIC,
                String.valueOf(bet.getBetId()),
                bet
        );
    }
}