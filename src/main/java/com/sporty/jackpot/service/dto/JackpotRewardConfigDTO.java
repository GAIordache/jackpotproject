package com.sporty.jackpot.service.dto;

import com.sporty.jackpot.model.enumeration.ConfigurationType;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.JackpotRewardConfig} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotRewardConfigDTO implements Serializable {

    private Long id;

    private ConfigurationType type;

    private List<RewardPercentageCurrentAmountTupleDTO>
            rewardPercentageCurrentAmountTuples;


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

    public List<RewardPercentageCurrentAmountTupleDTO>
    getRewardPercentageCurrentAmountTuples() {
        return rewardPercentageCurrentAmountTuples;
    }


    public void setRewardPercentageCurrentAmountTuples(
            List<RewardPercentageCurrentAmountTupleDTO> tuples
    ) {
        this.rewardPercentageCurrentAmountTuples = tuples;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotRewardConfigDTO)) {
            return false;
        }

        JackpotRewardConfigDTO jackpotRewardConfigDTO = (JackpotRewardConfigDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jackpotRewardConfigDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotRewardConfigDTO{" +
            "id=" + getId() +
            ", type='" + getType() + "'" +
                ", rewardPercentageCurrentAmountTuples=" +
                getRewardPercentageCurrentAmountTuples() +
            "}";
    }
}
