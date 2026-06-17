package com.sporty.jackpot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.Instant;

/**
 * A JackpotReward.
 */
@Entity
@Table(name = "jackpot_reward")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotReward implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "jackpot_reward_amount")
    private Double jackpotRewardAmount;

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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public JackpotReward id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getJackpotRewardAmount() {
        return this.jackpotRewardAmount;
    }

    public JackpotReward jackpotRewardAmount(Double jackpotRewardAmount) {
        this.setJackpotRewardAmount(jackpotRewardAmount);
        return this;
    }

    public void setJackpotRewardAmount(Double jackpotRewardAmount) {
        this.jackpotRewardAmount = jackpotRewardAmount;
    }

    public Instant getCreatedAtDate() {
        return this.createdAtDate;
    }

    public JackpotReward createdAtDate(Instant createdAtDate) {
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

    public JackpotReward user(Long user) {
        this.setUser(user);
        return this;
    }

    public Bet getBet() {
        return this.bet;
    }

    public void setBet(Bet bet) {
        if (this.bet != null) {
            this.bet.setJackpotReward(null);
        }
        if (bet != null) {
            bet.setJackpotReward(this);
        }
        this.bet = bet;
    }

    public JackpotReward bet(Bet bet) {
        this.setBet(bet);
        return this;
    }

    public Jackpot getJackpot() {
        return this.jackpot;
    }

    public void setJackpot(Jackpot jackpot) {
        this.jackpot = jackpot;
    }

    public JackpotReward jackpot(Jackpot jackpot) {
        this.setJackpot(jackpot);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotReward)) {
            return false;
        }
        return getId() != null && getId().equals(((JackpotReward) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotReward{" +
            "id=" + getId() +
            ", jackpotRewardAmount=" + getJackpotRewardAmount() +
            ", createdAtDate='" + getCreatedAtDate() + "'" +
            "}";
    }
}
