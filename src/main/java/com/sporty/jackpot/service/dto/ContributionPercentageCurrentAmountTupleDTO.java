package com.sporty.jackpot.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.ContributionPercentageCurrentAmountTuple} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ContributionPercentageCurrentAmountTupleDTO implements Serializable {

    private Long id;

    private Double percentage;

    private Double amount;

    /**
     * Reference to JackpotContributionConfig
     */
    private Long jackpotContributionConfigId;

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

    public Long getJackpotContributionConfigId() {
        return jackpotContributionConfigId;
    }

    public void setJackpotContributionConfigId(Long jackpotContributionConfigId) {
        this.jackpotContributionConfigId = jackpotContributionConfigId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ContributionPercentageCurrentAmountTupleDTO)) {
            return false;
        }

        ContributionPercentageCurrentAmountTupleDTO contributionPercentageCurrentAmountTupleDTO =
            (ContributionPercentageCurrentAmountTupleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, contributionPercentageCurrentAmountTupleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ContributionPercentageCurrentAmountTupleDTO{" +
            "id=" + getId() +
            ", percentage=" + getPercentage() +
            ", amount=" + getAmount() +
                ", jackpotContributionConfigId=" + getJackpotContributionConfigId() +
            "}";
    }
}
