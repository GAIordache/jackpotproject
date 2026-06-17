package com.sporty.jackpot.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.Bet} entity.
 */
@Schema(description = "A bet placed by a user into a jackpot")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BetDTO implements Serializable {

    private Long id;

    private Double betAmount;

    private JackpotDTO jackpot;

    private JackpotContributionDTO jackpotContribution;

    private JackpotRewardDTO jackpotReward;

    private Long user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBetAmount() {
        return betAmount;
    }

    public void setBetAmount(Double betAmount) {
        this.betAmount = betAmount;
    }

    public JackpotDTO getJackpot() {
        return jackpot;
    }

    public void setJackpot(JackpotDTO jackpot) {
        this.jackpot = jackpot;
    }

    public JackpotContributionDTO getJackpotContribution() {
        return jackpotContribution;
    }

    public void setJackpotContribution(JackpotContributionDTO jackpotContribution) {
        this.jackpotContribution = jackpotContribution;
    }

    public JackpotRewardDTO getJackpotReward() {
        return jackpotReward;
    }

    public void setJackpotReward(JackpotRewardDTO jackpotReward) {
        this.jackpotReward = jackpotReward;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BetDTO)) {
            return false;
        }

        BetDTO betDTO = (BetDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, betDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BetDTO{" +
            "id=" + getId() +
            ", betAmount=" + getBetAmount() +
            ", jackpot=" + getJackpot() +
            ", jackpotContribution=" + getJackpotContribution() +
            ", jackpotReward=" + getJackpotReward() +
            ", user=" + getUser() +
            "}";
    }
}
