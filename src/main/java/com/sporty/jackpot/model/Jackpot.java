package com.sporty.jackpot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Jackpot.
 */
@Entity
@Table(name = "jackpot")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Jackpot implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "initial_pool_value")
    private Double initialPoolValue;

    @Column(name = "current_jackpot_amount")
    private Double currentJackpotAmount;

    @JsonIgnoreProperties(value = { "jackpot" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn
    private JackpotContributionConfig jackpotContributionConfig;

    @JsonIgnoreProperties(value = { "jackpot" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn
    private JackpotRewardConfig jackpotRewardConfig;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "jackpot")
    @JsonIgnoreProperties(value = { "user", "bet", "jackpot" }, allowSetters = true)
    private Set<JackpotContribution> jackpotContributions = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "jackpot")
    @JsonIgnoreProperties(value = { "user", "bet", "jackpot" }, allowSetters = true)
    private Set<JackpotReward> jackpotRewards = new HashSet<>();


    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Jackpot id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getInitialPoolValue() {
        return this.initialPoolValue;
    }

    public Jackpot initialPoolValue(Double initialPoolValue) {
        this.setInitialPoolValue(initialPoolValue);
        return this;
    }

    public void setInitialPoolValue(Double initialPoolValue) {
        this.initialPoolValue = initialPoolValue;
    }

    public Double getCurrentJackpotAmount() {
        return this.currentJackpotAmount;
    }

    public Jackpot currentJackpotAmount(Double currentJackpotAmount) {
        this.setCurrentJackpotAmount(currentJackpotAmount);
        return this;
    }

    public void setCurrentJackpotAmount(Double currentJackpotAmount) {
        this.currentJackpotAmount = currentJackpotAmount;
    }

    public JackpotContributionConfig getJackpotContributionConfig() {
        return this.jackpotContributionConfig;
    }

    public void setJackpotContributionConfig(JackpotContributionConfig jackpotContributionConfig) {
        this.jackpotContributionConfig = jackpotContributionConfig;
    }

    public Jackpot jackpotContributionConfig(JackpotContributionConfig jackpotContributionConfig) {
        this.setJackpotContributionConfig(jackpotContributionConfig);
        return this;
    }

    public JackpotRewardConfig getJackpotRewardConfig() {
        return this.jackpotRewardConfig;
    }

    public void setJackpotRewardConfig(JackpotRewardConfig jackpotRewardConfig) {
        this.jackpotRewardConfig = jackpotRewardConfig;
    }

    public Jackpot jackpotRewardConfig(JackpotRewardConfig jackpotRewardConfig) {
        this.setJackpotRewardConfig(jackpotRewardConfig);
        return this;
    }

    public Set<JackpotContribution> getJackpotContributions() {
        return this.jackpotContributions;
    }

    public void setJackpotContributions(Set<JackpotContribution> jackpotContributions) {
        if (this.jackpotContributions != null) {
            this.jackpotContributions.forEach(i -> i.setJackpot(null));
        }
        if (jackpotContributions != null) {
            jackpotContributions.forEach(i -> i.setJackpot(this));
        }
        this.jackpotContributions = jackpotContributions;
    }

    public Jackpot jackpotContributions(Set<JackpotContribution> jackpotContributions) {
        this.setJackpotContributions(jackpotContributions);
        return this;
    }

    public Jackpot addJackpotContribution(JackpotContribution jackpotContribution) {
        this.jackpotContributions.add(jackpotContribution);
        jackpotContribution.setJackpot(this);
        return this;
    }

    public Jackpot removeJackpotContribution(JackpotContribution jackpotContribution) {
        this.jackpotContributions.remove(jackpotContribution);
        jackpotContribution.setJackpot(null);
        return this;
    }

    public Set<JackpotReward> getJackpotRewards() {
        return this.jackpotRewards;
    }

    public void setJackpotRewards(Set<JackpotReward> jackpotRewards) {
        if (this.jackpotRewards != null) {
            this.jackpotRewards.forEach(i -> i.setJackpot(null));
        }
        if (jackpotRewards != null) {
            jackpotRewards.forEach(i -> i.setJackpot(this));
        }
        this.jackpotRewards = jackpotRewards;
    }

    public Jackpot jackpotRewards(Set<JackpotReward> jackpotRewards) {
        this.setJackpotRewards(jackpotRewards);
        return this;
    }

    public Jackpot addJackpotReward(JackpotReward jackpotReward) {
        this.jackpotRewards.add(jackpotReward);
        jackpotReward.setJackpot(this);
        return this;
    }

    public Jackpot removeJackpotReward(JackpotReward jackpotReward) {
        this.jackpotRewards.remove(jackpotReward);
        jackpotReward.setJackpot(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Jackpot)) {
            return false;
        }
        return getId() != null && getId().equals(((Jackpot) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Jackpot{" +
            "id=" + getId() +
            ", initialPoolValue=" + getInitialPoolValue() +
            ", currentJackpotAmount=" + getCurrentJackpotAmount() +
            "}";
    }
}
