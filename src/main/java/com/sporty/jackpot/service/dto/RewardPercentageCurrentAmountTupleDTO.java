package com.sporty.jackpot.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.RewardPercentageCurrentAmountTuple} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RewardPercentageCurrentAmountTupleDTO implements Serializable {

    private Long id;

    private Double percentage;

    private Double amount;

    /**
     * Reference to JackpotRewardConfig
     */
    private Long jackpotRewardConfigId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getJackpotRewardConfigId() {
        return jackpotRewardConfigId;
    }

    public void setJackpotRewardConfigId(Long jackpotRewardConfigId) {
        this.jackpotRewardConfigId = jackpotRewardConfigId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RewardPercentageCurrentAmountTupleDTO)) {
            return false;
        }

        RewardPercentageCurrentAmountTupleDTO rewardPercentageCurrentAmountTupleDTO = (RewardPercentageCurrentAmountTupleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, rewardPercentageCurrentAmountTupleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RewardPercentageCurrentAmountTupleDTO{" +
            "id=" + getId() +
            ", percentage=" + getPercentage() +
            ", amount=" + getAmount() +
                ", jackpotRewardConfigId=" + getJackpotRewardConfigId() +
            "}";
    }
}
