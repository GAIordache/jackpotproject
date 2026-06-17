package com.sporty.jackpot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.io.Serializable;

/**
 * A bet placed by a user into a jackpot
 */
@Entity
@Table(name = "bet")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Bet implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "bet_amount")
    private Double betAmount;

    @JsonIgnoreProperties(
        value = { "jackpotContributionConfig", "jackpotRewardConfig", "jackpotContributions", "jackpotRewards", "bet" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jackpot_id")
    private Jackpot jackpot;

    @JsonIgnoreProperties(value = { "user", "bet", "jackpot" }, allowSetters = true)
    @OneToOne(
            mappedBy = "bet",
            fetch = FetchType.LAZY
    )
    private JackpotContribution jackpotContribution;

    @JsonIgnoreProperties(value = { "user", "bet", "jackpot" }, allowSetters = true)
    @OneToOne(
            mappedBy = "bet",
            fetch = FetchType.LAZY
    )
    private JackpotReward jackpotReward;

    @Column(name = "user_id")
    private Long user;

    public Long getId() {
        return this.id;
    }

    public Bet id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBetAmount() {
        return this.betAmount;
    }

    public Bet betAmount(Double betAmount) {
        this.setBetAmount(betAmount);
        return this;
    }

    public void setBetAmount(Double betAmount) {
        this.betAmount = betAmount;
    }

    public Jackpot getJackpot() {
        return this.jackpot;
    }

    public void setJackpot(Jackpot jackpot) {
        this.jackpot = jackpot;
    }

    public Bet jackpot(Jackpot jackpot) {
        this.setJackpot(jackpot);
        return this;
    }

    public JackpotContribution getJackpotContribution() {
        return this.jackpotContribution;
    }

    public void setJackpotContribution(JackpotContribution jackpotContribution) {
        this.jackpotContribution = jackpotContribution;
    }

    public Bet jackpotContribution(JackpotContribution jackpotContribution) {
        this.setJackpotContribution(jackpotContribution);
        return this;
    }

    public JackpotReward getJackpotReward() {
        return this.jackpotReward;
    }

    public void setJackpotReward(JackpotReward jackpotReward) {
        this.jackpotReward = jackpotReward;
    }

    public Bet jackpotReward(JackpotReward jackpotReward) {
        this.setJackpotReward(jackpotReward);
        return this;
    }

    public Long getUser() {
        return this.user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Bet user(Long user) {
        this.setUser(user);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Bet)) {
            return false;
        }
        return getId() != null && getId().equals(((Bet) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Bet{" +
            "id=" + getId() +
            ", betAmount=" + getBetAmount() +
            "}";
    }
}
