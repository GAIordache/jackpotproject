package com.sporty.jackpot.kafka;

import java.math.BigDecimal;

public class BetKafkaMessage {

    private Long betId;
    private Long userId;
    private Long jackpotId;
    private Double betAmount;

    public BetKafkaMessage() {}

    public BetKafkaMessage(Long betId, Long userId, Long jackpotId, Double betAmount) {
        this.betId = betId;
        this.userId = userId;
        this.jackpotId = jackpotId;
        this.betAmount = betAmount;
    }

    public Long getBetId() {
        return betId;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getJackpotId() {
        return jackpotId;
    }

    public Double getBetAmount() {
        return betAmount;
    }
}