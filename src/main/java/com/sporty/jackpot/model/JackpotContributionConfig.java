package com.sporty.jackpot.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sporty.jackpot.model.enumeration.ConfigurationType;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A JackpotContributionConfig.
 */
@Entity
@Table(name = "jackpot_contribution_config")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotContributionConfig implements Serializable {

    //TODO create a parent and from there create VARIABLE/FIXED CONFIGS + whatever we need in the future

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private ConfigurationType type;

    @JsonIgnoreProperties(
        value = { "jackpotContributionConfig", "jackpotRewardConfig", "jackpotContributions", "jackpotRewards", "bet" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "jackpotContributionConfig")
    private Jackpot jackpot;

    @OneToMany(
            mappedBy = "jackpotContributionConfig",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<ContributionPercentageCurrentAmountTuple> contributionPercentageCurrentAmountTuples =
            new ArrayList<>();

    public Long getId() {
        return this.id;
    }

    public JackpotContributionConfig id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ConfigurationType getType() {
        return this.type;
    }

    public JackpotContributionConfig type(ConfigurationType type) {
        this.setType(type);
        return this;
    }

    public void setType(ConfigurationType type) {
        this.type = type;
    }

    public Jackpot getJackpot() {
        return this.jackpot;
    }

    public void setJackpot(Jackpot jackpot) {
        if (this.jackpot != null) {
            this.jackpot.setJackpotContributionConfig(null);
        }
        if (jackpot != null) {
            jackpot.setJackpotContributionConfig(this);
        }
        this.jackpot = jackpot;
    }

    public JackpotContributionConfig jackpot(Jackpot jackpot) {
        this.setJackpot(jackpot);
        return this;
    }

    public List<ContributionPercentageCurrentAmountTuple> getContributionPercentageCurrentAmountTuples() {
        return this.contributionPercentageCurrentAmountTuples;
    }


    public void setContributionPercentageCurrentAmountTuples(
            List<ContributionPercentageCurrentAmountTuple> tuples
    ) {
        this.contributionPercentageCurrentAmountTuples.clear();

        if (tuples != null) {
            tuples.forEach(this::addContributionPercentageCurrentAmountTuple);
        }
    }


    public JackpotContributionConfig addContributionPercentageCurrentAmountTuple(
            ContributionPercentageCurrentAmountTuple tuple
    ) {
        this.contributionPercentageCurrentAmountTuples.add(tuple);
        tuple.setJackpotContributionConfig(this);
        return this;
    }


    public JackpotContributionConfig removeContributionPercentageCurrentAmountTuple(
            ContributionPercentageCurrentAmountTuple tuple
    ) {
        this.contributionPercentageCurrentAmountTuples.remove(tuple);
        tuple.setJackpotContributionConfig(null);
        return this;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotContributionConfig)) {
            return false;
        }
        return getId() != null && getId().equals(((JackpotContributionConfig) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotContributionConfig{" +
            "id=" + getId() +
            ", type='" + getType() + "'" +
            "}";
    }
}
