package com.sporty.jackpot.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.Jackpot} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotDTO implements Serializable {

    private Long id;

    private Double initialPoolValue;

    private Double currentJackpotAmount;

    private JackpotContributionConfigDTO jackpotContributionConfig;

    private JackpotRewardConfigDTO jackpotRewardConfig;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getInitialPoolValue() {
        return initialPoolValue;
    }

    public void setInitialPoolValue(Double initialPoolValue) {
        this.initialPoolValue = initialPoolValue;
    }

    public Double getCurrentJackpotAmount() {
        return currentJackpotAmount;
    }

    public void setCurrentJackpotAmount(Double currentJackpotAmount) {
        this.currentJackpotAmount = currentJackpotAmount;
    }

    public JackpotContributionConfigDTO getJackpotContributionConfig() {
        return jackpotContributionConfig;
    }

    public void setJackpotContributionConfig(JackpotContributionConfigDTO jackpotContributionConfig) {
        this.jackpotContributionConfig = jackpotContributionConfig;
    }

    public JackpotRewardConfigDTO getJackpotRewardConfig() {
        return jackpotRewardConfig;
    }

    public void setJackpotRewardConfig(JackpotRewardConfigDTO jackpotRewardConfig) {
        this.jackpotRewardConfig = jackpotRewardConfig;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotDTO)) {
            return false;
        }

        JackpotDTO jackpotDTO = (JackpotDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jackpotDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotDTO{" +
            "id=" + getId() +
            ", initialPoolValue=" + getInitialPoolValue() +
            ", currentJackpotAmount=" + getCurrentJackpotAmount() +
            ", jackpotContributionConfig=" + getJackpotContributionConfig() +
            ", jackpotRewardConfig=" + getJackpotRewardConfig() +
            "}";
    }
}
