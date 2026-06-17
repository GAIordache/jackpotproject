package com.sporty.jackpot.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A RewardPercentageCurrentAmountTuple.
 */
@Entity
@Table(name = "reward_percentage_current_amount_tuple")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RewardPercentageCurrentAmountTuple implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "percentage")
    private Double percentage;

    @Column(name = "amount")
    private Double amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jackpot_reward_config_id")
    private JackpotRewardConfig jackpotRewardConfig;

    public JackpotRewardConfig getJackpotRewardConfig() {
        return jackpotRewardConfig;
    }


    public void setJackpotRewardConfig(
            JackpotRewardConfig jackpotRewardConfig
    ) {
        this.jackpotRewardConfig = jackpotRewardConfig;
    }

    public Long getId() {
        return this.id;
    }

    public RewardPercentageCurrentAmountTuple id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPercentage() {
        return this.percentage;
    }

    public RewardPercentageCurrentAmountTuple percentage(Double percentage) {
        this.setPercentage(percentage);
        return this;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public Double getAmount() {
        return this.amount;
    }

    public RewardPercentageCurrentAmountTuple amount(Double amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RewardPercentageCurrentAmountTuple)) {
            return false;
        }
        return getId() != null && getId().equals(((RewardPercentageCurrentAmountTuple) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RewardPercentageCurrentAmountTuple{" +
            "id=" + getId() +
            ", percentage=" + getPercentage() +
            ", amount=" + getAmount() +
            "}";
    }
}
