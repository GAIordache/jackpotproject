package com.sporty.jackpot.service.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

/**
 * Criteria class for the {@link com.sporty.jackpot.model.Bet} entity. This class is used
 * in {@link com.sporty.jackpot.controller.BetResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /bets?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BetCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private DoubleFilter betAmount;

    private LongFilter jackpotId;

    private LongFilter jackpotContributionId;

    private LongFilter jackpotRewardId;

    private LongFilter userId;

    private Boolean distinct;

    public BetCriteria() {}

    public BetCriteria(BetCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.betAmount = other.optionalBetAmount().map(DoubleFilter::copy).orElse(null);
        this.jackpotId = other.optionalJackpotId().map(LongFilter::copy).orElse(null);
        this.jackpotContributionId = other.optionalJackpotContributionId().map(LongFilter::copy).orElse(null);
        this.jackpotRewardId = other.optionalJackpotRewardId().map(LongFilter::copy).orElse(null);
        this.userId = other.optionalUserId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public BetCriteria copy() {
        return new BetCriteria(this);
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

    public DoubleFilter getBetAmount() {
        return betAmount;
    }

    public Optional<DoubleFilter> optionalBetAmount() {
        return Optional.ofNullable(betAmount);
    }

    public DoubleFilter betAmount() {
        if (betAmount == null) {
            setBetAmount(new DoubleFilter());
        }
        return betAmount;
    }

    public void setBetAmount(DoubleFilter betAmount) {
        this.betAmount = betAmount;
    }

    public LongFilter getJackpotId() {
        return jackpotId;
    }

    public Optional<LongFilter> optionalJackpotId() {
        return Optional.ofNullable(jackpotId);
    }

    public LongFilter jackpotId() {
        if (jackpotId == null) {
            setJackpotId(new LongFilter());
        }
        return jackpotId;
    }

    public void setJackpotId(LongFilter jackpotId) {
        this.jackpotId = jackpotId;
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

    public LongFilter getUserId() {
        return userId;
    }

    public Optional<LongFilter> optionalUserId() {
        return Optional.ofNullable(userId);
    }

    public LongFilter userId() {
        if (userId == null) {
            setUserId(new LongFilter());
        }
        return userId;
    }

    public void setUserId(LongFilter userId) {
        this.userId = userId;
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
        final BetCriteria that = (BetCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(betAmount, that.betAmount) &&
            Objects.equals(jackpotId, that.jackpotId) &&
            Objects.equals(jackpotContributionId, that.jackpotContributionId) &&
            Objects.equals(jackpotRewardId, that.jackpotRewardId) &&
            Objects.equals(userId, that.userId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, betAmount, jackpotId, jackpotContributionId, jackpotRewardId, userId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BetCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalBetAmount().map(f -> "betAmount=" + f + ", ").orElse("") +
            optionalJackpotId().map(f -> "jackpotId=" + f + ", ").orElse("") +
            optionalJackpotContributionId().map(f -> "jackpotContributionId=" + f + ", ").orElse("") +
            optionalJackpotRewardId().map(f -> "jackpotRewardId=" + f + ", ").orElse("") +
            optionalUserId().map(f -> "userId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
