package com.sporty.jackpot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.Instant;

/**
 * A JackpotContribution.
 */
@Entity
@Table(name = "jackpot_contribution")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotContribution implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "stake_amount")
    private Double stakeAmount;

    @Column(name = "contribution_amount")
    private Double contributionAmount;

    @Column(name = "current_jackpot_amount")
    private Double currentJackpotAmount;

    @Column(name = "created_at_date")
    private Instant createdAtDate;

    @Column(name = "user_id")
    private Long user;

    @JsonIgnoreProperties(value = { "jackpot", "jackpotContribution", "jackpotReward", "user" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bet_id", unique = true)
    private Bet bet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(
        value = { "jackpotContributionConfig", "jackpotRewardConfig", "jackpotContributions", "jackpotRewards", "bet" },
        allowSetters = true
    )
    private Jackpot jackpot;

    public Long getId() {
        return this.id;
    }

    public JackpotContribution id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getStakeAmount() {
        return this.stakeAmount;
    }

    public JackpotContribution stakeAmount(Double stakeAmount) {
        this.setStakeAmount(stakeAmount);
        return this;
    }

    public void setStakeAmount(Double stakeAmount) {
        this.stakeAmount = stakeAmount;
    }

    public Double getContributionAmount() {
        return this.contributionAmount;
    }

    public JackpotContribution contributionAmount(Double contributionAmount) {
        this.setContributionAmount(contributionAmount);
        return this;
    }

    public void setContributionAmount(Double contributionAmount) {
        this.contributionAmount = contributionAmount;
    }

    public Double getCurrentJackpotAmount() {
        return this.currentJackpotAmount;
    }

    public JackpotContribution currentJackpotAmount(Double currentJackpotAmount) {
        this.setCurrentJackpotAmount(currentJackpotAmount);
        return this;
    }

    public void setCurrentJackpotAmount(Double currentJackpotAmount) {
        this.currentJackpotAmount = currentJackpotAmount;
    }

    public Instant getCreatedAtDate() {
        return this.createdAtDate;
    }

    public JackpotContribution createdAtDate(Instant createdAtDate) {
        this.setCreatedAtDate(createdAtDate);
        return this;
    }

    public void setCreatedAtDate(Instant createdAtDate) {
        this.createdAtDate = createdAtDate;
    }

    public Long getUser() {
        return this.user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public JackpotContribution user(Long user) {
        this.setUser(user);
        return this;
    }

    public Bet getBet() {
        return this.bet;
    }

    public void setBet(Bet bet) {
        if (this.bet != null) {
            this.bet.setJackpotContribution(null);
        }
        if (bet != null) {
            bet.setJackpotContribution(this);
        }
        this.bet = bet;
    }

    public JackpotContribution bet(Bet bet) {
        this.setBet(bet);
        return this;
    }

    public Jackpot getJackpot() {
        return this.jackpot;
    }

    public void setJackpot(Jackpot jackpot) {
        this.jackpot = jackpot;
    }

    public JackpotContribution jackpot(Jackpot jackpot) {
        this.setJackpot(jackpot);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotContribution)) {
            return false;
        }
        return getId() != null && getId().equals(((JackpotContribution) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotContribution{" +
            "id=" + getId() +
            ", stakeAmount=" + getStakeAmount() +
            ", contributionAmount=" + getContributionAmount() +
            ", currentJackpotAmount=" + getCurrentJackpotAmount() +
            ", createdAtDate='" + getCreatedAtDate() + "'" +
            "}";
    }
}
