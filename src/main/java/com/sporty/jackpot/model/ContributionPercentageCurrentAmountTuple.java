package com.sporty.jackpot.model;

import jakarta.persistence.*;

import java.io.Serializable;

/**
 * A ContributionPercentageCurrentAmountTuple.
 */
@Entity
@Table(name = "contribution_percentage_current_amount_tuple")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ContributionPercentageCurrentAmountTuple implements Serializable {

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
    @JoinColumn(name = "jackpot_contribution_config_id")
    private JackpotContributionConfig jackpotContributionConfig;

    public JackpotContributionConfig getJackpotContributionConfig() {
        return jackpotContributionConfig;
    }


    public void setJackpotContributionConfig(
            JackpotContributionConfig jackpotContributionConfig
    ) {
        this.jackpotContributionConfig = jackpotContributionConfig;
    }

    public Long getId() {
        return this.id;
    }

    public ContributionPercentageCurrentAmountTuple id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPercentage() {
        return this.percentage;
    }

    public ContributionPercentageCurrentAmountTuple percentage(Double percentage) {
        this.setPercentage(percentage);
        return this;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public Double getAmount() {
        return this.amount;
    }

    public ContributionPercentageCurrentAmountTuple amount(Double amount) {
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
        if (!(o instanceof ContributionPercentageCurrentAmountTuple)) {
            return false;
        }
        return getId() != null && getId().equals(((ContributionPercentageCurrentAmountTuple) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ContributionPercentageCurrentAmountTuple{" +
            "id=" + getId() +
            ", percentage=" + getPercentage() +
            ", amount=" + getAmount() +
            "}";
    }
}
