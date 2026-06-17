package com.sporty.jackpot.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.sporty.jackpot.model.JackpotReward} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotRewardDTO implements Serializable {

    private Long id;

    private Double jackpotRewardAmount;

    private Instant createdAtDate;

    private Long user;

    private Long betId;

    private Long jackpotId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getJackpotRewardAmount() {
        return jackpotRewardAmount;
    }

    public void setJackpotRewardAmount(Double jackpotRewardAmount) {
        this.jackpotRewardAmount = jackpotRewardAmount;
    }

    public Instant getCreatedAtDate() {
        return createdAtDate;
    }

    public void setCreatedAtDate(Instant createdAtDate) {
        this.createdAtDate = createdAtDate;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getBetId() {
        return betId;
    }

    public void setBetId(Long betId) {
        this.betId = betId;
    }

    public Long getJackpotId() {
        return jackpotId;
    }

    public void setJackpotId(Long jackpotId) {
        this.jackpotId = jackpotId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JackpotRewardDTO)) {
            return false;
        }

        JackpotRewardDTO jackpotRewardDTO = (JackpotRewardDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, jackpotRewardDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotRewardDTO{" +
            "id=" + getId() +
            ", jackpotRewardAmount=" + getJackpotRewardAmount() +
            ", createdAtDate='" + getCreatedAtDate() + "'" +
            ", user=" + getUser() +
            ", jackpotId=" + getJackpotId() +
                ", betId=" + getBetId() +
            "}";
    }
}
