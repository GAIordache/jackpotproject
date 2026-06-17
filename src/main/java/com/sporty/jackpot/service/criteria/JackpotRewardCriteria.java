package com.sporty.jackpot.service.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

/**
 * Criteria class for the {@link com.sporty.jackpot.model.JackpotReward} entity. This class is used
 * in {@link com.sporty.jackpot.controller.JackpotRewardResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /jackpot-rewards?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotRewardCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private DoubleFilter jackpotRewardAmount;

    private InstantFilter createdAtDate;

    private LongFilter userId;

    private LongFilter betId;

    private LongFilter jackpotId;

    private Boolean distinct;

    public JackpotRewardCriteria() {}

    public JackpotRewardCriteria(JackpotRewardCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.jackpotRewardAmount = other.optionalJackpotRewardAmount().map(DoubleFilter::copy).orElse(null);
        this.createdAtDate = other.optionalCreatedAtDate().map(InstantFilter::copy).orElse(null);
        this.userId = other.optionalUserId().map(LongFilter::copy).orElse(null);
        this.betId = other.optionalBetId().map(LongFilter::copy).orElse(null);
        this.jackpotId = other.optionalJackpotId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public JackpotRewardCriteria copy() {
        return new JackpotRewardCriteria(this);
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

    public DoubleFilter getJackpotRewardAmount() {
        return jackpotRewardAmount;
    }

    public Optional<DoubleFilter> optionalJackpotRewardAmount() {
        return Optional.ofNullable(jackpotRewardAmount);
    }

    public DoubleFilter jackpotRewardAmount() {
        if (jackpotRewardAmount == null) {
            setJackpotRewardAmount(new DoubleFilter());
        }
        return jackpotRewardAmount;
    }

    public void setJackpotRewardAmount(DoubleFilter jackpotRewardAmount) {
        this.jackpotRewardAmount = jackpotRewardAmount;
    }

    public InstantFilter getCreatedAtDate() {
        return createdAtDate;
    }

    public Optional<InstantFilter> optionalCreatedAtDate() {
        return Optional.ofNullable(createdAtDate);
    }

    public InstantFilter createdAtDate() {
        if (createdAtDate == null) {
            setCreatedAtDate(new InstantFilter());
        }
        return createdAtDate;
    }

    public void setCreatedAtDate(InstantFilter createdAtDate) {
        this.createdAtDate = createdAtDate;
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
        final JackpotRewardCriteria that = (JackpotRewardCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(jackpotRewardAmount, that.jackpotRewardAmount) &&
            Objects.equals(createdAtDate, that.createdAtDate) &&
            Objects.equals(userId, that.userId) &&
            Objects.equals(betId, that.betId) &&
            Objects.equals(jackpotId, that.jackpotId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, jackpotRewardAmount, createdAtDate, userId, betId, jackpotId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotRewardCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalJackpotRewardAmount().map(f -> "jackpotRewardAmount=" + f + ", ").orElse("") +
            optionalCreatedAtDate().map(f -> "createdAtDate=" + f + ", ").orElse("") +
            optionalUserId().map(f -> "userId=" + f + ", ").orElse("") +
            optionalBetId().map(f -> "betId=" + f + ", ").orElse("") +
            optionalJackpotId().map(f -> "jackpotId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
