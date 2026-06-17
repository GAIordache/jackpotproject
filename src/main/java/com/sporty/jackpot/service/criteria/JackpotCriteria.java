package com.sporty.jackpot.service.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

/**
 * Criteria class for the {@link com.sporty.jackpot.model.Jackpot} entity. This class is used
 * in {@link com.sporty.jackpot.controller.JackpotResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /jackpots?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private DoubleFilter initialPoolValue;

    private DoubleFilter currentJackpotAmount;

    private LongFilter jackpotContributionConfigId;

    private LongFilter jackpotRewardConfigId;

    private LongFilter jackpotContributionId;

    private LongFilter jackpotRewardId;

    private LongFilter betId;

    private Boolean distinct;

    public JackpotCriteria() {}

    public JackpotCriteria(JackpotCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.initialPoolValue = other.optionalInitialPoolValue().map(DoubleFilter::copy).orElse(null);
        this.currentJackpotAmount = other.optionalCurrentJackpotAmount().map(DoubleFilter::copy).orElse(null);
        this.jackpotContributionConfigId = other.optionalJackpotContributionConfigId().map(LongFilter::copy).orElse(null);
        this.jackpotRewardConfigId = other.optionalJackpotRewardConfigId().map(LongFilter::copy).orElse(null);
        this.jackpotContributionId = other.optionalJackpotContributionId().map(LongFilter::copy).orElse(null);
        this.jackpotRewardId = other.optionalJackpotRewardId().map(LongFilter::copy).orElse(null);
        this.betId = other.optionalBetId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public JackpotCriteria copy() {
        return new JackpotCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public DoubleFilter getInitialPoolValue() {
        return initialPoolValue;
    }

    public Optional<DoubleFilter> optionalInitialPoolValue() {
        return Optional.ofNullable(initialPoolValue);
    }

    public DoubleFilter initialPoolValue() {
        if (initialPoolValue == null) {
            setInitialPoolValue(new DoubleFilter());
        }
        return initialPoolValue;
    }

    public void setInitialPoolValue(DoubleFilter initialPoolValue) {
        this.initialPoolValue = initialPoolValue;
    }

    public DoubleFilter getCurrentJackpotAmount() {
        return currentJackpotAmount;
    }

    public Optional<DoubleFilter> optionalCurrentJackpotAmount() {
        return Optional.ofNullable(currentJackpotAmount);
    }

    public DoubleFilter currentJackpotAmount() {
        if (currentJackpotAmount == null) {
            setCurrentJackpotAmount(new DoubleFilter());
        }
        return currentJackpotAmount;
    }

    public void setCurrentJackpotAmount(DoubleFilter currentJackpotAmount) {
        this.currentJackpotAmount = currentJackpotAmount;
    }

    public LongFilter getJackpotContributionConfigId() {
        return jackpotContributionConfigId;
    }

    public Optional<LongFilter> optionalJackpotContributionConfigId() {
        return Optional.ofNullable(jackpotContributionConfigId);
    }

    public LongFilter jackpotContributionConfigId() {
        if (jackpotContributionConfigId == null) {
            setJackpotContributionConfigId(new LongFilter());
        }
        return jackpotContributionConfigId;
    }

    public void setJackpotContributionConfigId(LongFilter jackpotContributionConfigId) {
        this.jackpotContributionConfigId = jackpotContributionConfigId;
    }

    public LongFilter getJackpotRewardConfigId() {
        return jackpotRewardConfigId;
    }

    public Optional<LongFilter> optionalJackpotRewardConfigId() {
        return Optional.ofNullable(jackpotRewardConfigId);
    }

    public LongFilter jackpotRewardConfigId() {
        if (jackpotRewardConfigId == null) {
            setJackpotRewardConfigId(new LongFilter());
        }
        return jackpotRewardConfigId;
    }

    public void setJackpotRewardConfigId(LongFilter jackpotRewardConfigId) {
        this.jackpotRewardConfigId = jackpotRewardConfigId;
    }

    public LongFilter getJackpotContributionId() {
        return jackpotContributionId;
    }

    public Optional<LongFilter> optionalJackpotContributionId() {
        return Optional.ofNullable(jackpotContributionId);
    }

    public LongFilter jackpotContributionId() {
        if (jackpotContributionId == null) {
            setJackpotContributionId(new LongFilter());
        }
        return jackpotContributionId;
    }

    public void setJackpotContributionId(LongFilter jackpotContributionId) {
        this.jackpotContributionId = jackpotContributionId;
    }

    public LongFilter getJackpotRewardId() {
        return jackpotRewardId;
    }

    public Optional<LongFilter> optionalJackpotRewardId() {
        return Optional.ofNullable(jackpotRewardId);
    }

    public LongFilter jackpotRewardId() {
        if (jackpotRewardId == null) {
            setJackpotRewardId(new LongFilter());
        }
        return jackpotRewardId;
    }

    public void setJackpotRewardId(LongFilter jackpotRewardId) {
        this.jackpotRewardId = jackpotRewardId;
    }

    public LongFilter getBetId() {
        return betId;
    }

    public Optional<LongFilter> optionalBetId() {
        return Optional.ofNullable(betId);
    }

    public LongFilter betId() {
        if (betId == null) {
            setBetId(new LongFilter());
        }
        return betId;
    }

    public void setBetId(LongFilter betId) {
        this.betId = betId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final JackpotCriteria that = (JackpotCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(initialPoolValue, that.initialPoolValue) &&
            Objects.equals(currentJackpotAmount, that.currentJackpotAmount) &&
            Objects.equals(jackpotContributionConfigId, that.jackpotContributionConfigId) &&
            Objects.equals(jackpotRewardConfigId, that.jackpotRewardConfigId) &&
            Objects.equals(jackpotContributionId, that.jackpotContributionId) &&
            Objects.equals(jackpotRewardId, that.jackpotRewardId) &&
            Objects.equals(betId, that.betId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            initialPoolValue,
            currentJackpotAmount,
            jackpotContributionConfigId,
            jackpotRewardConfigId,
            jackpotContributionId,
            jackpotRewardId,
            betId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalInitialPoolValue().map(f -> "initialPoolValue=" + f + ", ").orElse("") +
            optionalCurrentJackpotAmount().map(f -> "currentJackpotAmount=" + f + ", ").orElse("") +
            optionalJackpotContributionConfigId().map(f -> "jackpotContributionConfigId=" + f + ", ").orElse("") +
            optionalJackpotRewardConfigId().map(f -> "jackpotRewardConfigId=" + f + ", ").orElse("") +
            optionalJackpotContributionId().map(f -> "jackpotContributionId=" + f + ", ").orElse("") +
            optionalJackpotRewardId().map(f -> "jackpotRewardId=" + f + ", ").orElse("") +
            optionalBetId().map(f -> "betId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
