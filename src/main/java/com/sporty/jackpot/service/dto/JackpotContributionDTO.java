package com.sporty.jackpot.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.JackpotContribution} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotContributionDTO implements Serializable {

    private Long id;

    private Double stakeAmount;

    private Double contributionAmount;

    private Double currentJackpotAmount;

    private Instant createdAtDate;

    private Long user;

    private Long betId;

    private Long jackpotId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getStakeAmount() {
        return stakeAmount;
    }

    public void setStakeAmount(Double stakeAmount) {
        this.stakeAmount = stakeAmount;
    }

    public Double getContributionAmount() {
        return contributionAmount;
    }

    public void setContributionAmount(Double contributionAmount) {
        this.contributionAmount = contributionAmount;
    }

    public Double getCurrentJackpotAmount() {
        return currentJackpotAmount;
    }

    public void setCurrentJackpotAmount(Double currentJackpotAmount) {
        this.currentJackpotAmount = currentJackpotAmount;
    }

    public Instant getCreatedAtDate() {
        return createdAtDate;
    }

    public void setCreatedAtDate(Instant createdAtDate) {
        this.createdAtDate = createdAtDate;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getBetId() {
        return betId;
    }

    public void setBetId(Long betId) {
        this.betId = betId;
    }

    public Long getJackpotId() {
        return jackpotId;
    }

    public void setJackpotId(Long jackpotId) {
        this.jackpotId = jackpotId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotContributionDTO)) {
            return false;
        }

        JackpotContributionDTO jackpotContributionDTO = (JackpotContributionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jackpotContributionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotContributionDTO{" +
            "id=" + getId() +
            ", stakeAmount=" + getStakeAmount() +
            ", contributionAmount=" + getContributionAmount() +
            ", currentJackpotAmount=" + getCurrentJackpotAmount() +
            ", createdAtDate='" + getCreatedAtDate() + "'" +
            ", user=" + getUser() +
            ", jackpotId=" + getJackpotId() +
                ", betId=" + getBetId() +
            "}";
    }
}
