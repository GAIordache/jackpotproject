package com.sporty.jackpot.service.dto;

import com.sporty.jackpot.model.enumeration.ConfigurationType;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.JackpotContributionConfig} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotContributionConfigDTO implements Serializable {

    private Long id;

    private ConfigurationType type;

    private List<ContributionPercentageCurrentAmountTupleDTO>
            contributionPercentageCurrentAmountTuples;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ConfigurationType getType() {
        return type;
    }

    public void setType(ConfigurationType type) {
        this.type = type;
    }

    public List<ContributionPercentageCurrentAmountTupleDTO>
    getContributionPercentageCurrentAmountTuples() {
        return contributionPercentageCurrentAmountTuples;
    }


    public void setContributionPercentageCurrentAmountTuples(
            List<ContributionPercentageCurrentAmountTupleDTO> tuples
    ) {
        this.contributionPercentageCurrentAmountTuples = tuples;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotContributionConfigDTO)) {
            return false;
        }

        JackpotContributionConfigDTO jackpotContributionConfigDTO = (JackpotContributionConfigDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jackpotContributionConfigDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotContributionConfigDTO{" +
            "id=" + getId() +
            ", type='" + getType() + "'" +
                ", contributionPercentageCurrentAmountTuples=" +
                getContributionPercentageCurrentAmountTuples() +
            "}";
    }
}
