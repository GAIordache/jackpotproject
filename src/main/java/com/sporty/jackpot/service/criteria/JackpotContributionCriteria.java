package com.sporty.jackpot.service.criteria;

import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

/**
 * Criteria class for the {@link com.sporty.jackpot.model.JackpotContribution} entity. This class is used
 * in {@link com.sporty.jackpot.controller.JackpotContributionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /jackpot-contributions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotContributionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private DoubleFilter stakeAmount;

    private DoubleFilter contributionAmount;

    private DoubleFilter currentJackpotAmount;

    private InstantFilter createdAtDate;

    private LongFilter userId;

    private LongFilter betId;

    private LongFilter jackpotId;

    private Boolean distinct;

    public JackpotContributionCriteria() {}

    public JackpotContributionCriteria(JackpotContributionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.stakeAmount = other.optionalStakeAmount().map(DoubleFilter::copy).orElse(null);
        this.contributionAmount = other.optionalContributionAmount().map(DoubleFilter::copy).orElse(null);
        this.currentJackpotAmount = other.optionalCurrentJackpotAmount().map(DoubleFilter::copy).orElse(null);
        this.createdAtDate = other.optionalCreatedAtDate().map(InstantFilter::copy).orElse(null);
        this.userId = other.optionalUserId().map(LongFilter::copy).orElse(null);
        this.betId = other.optionalBetId().map(LongFilter::copy).orElse(null);
        this.jackpotId = other.optionalJackpotId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public JackpotContributionCriteria copy() {
        return new JackpotContributionCriteria(this);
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

    public DoubleFilter getStakeAmount() {
        return stakeAmount;
    }

    public Optional<DoubleFilter> optionalStakeAmount() {
        return Optional.ofNullable(stakeAmount);
    }

    public DoubleFilter stakeAmount() {
        if (stakeAmount == null) {
            setStakeAmount(new DoubleFilter());
        }
        return stakeAmount;
    }

    public void setStakeAmount(DoubleFilter stakeAmount) {
        this.stakeAmount = stakeAmount;
    }

    public DoubleFilter getContributionAmount() {
        return contributionAmount;
    }

    public Optional<DoubleFilter> optionalContributionAmount() {
        return Optional.ofNullable(contributionAmount);
    }

    public DoubleFilter contributionAmount() {
        if (contributionAmount == null) {
            setContributionAmount(new DoubleFilter());
        }
        return contributionAmount;
    }

    public void setContributionAmount(DoubleFilter contributionAmount) {
        this.contributionAmount = contributionAmount;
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
        final JackpotContributionCriteria that = (JackpotContributionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(stakeAmount, that.stakeAmount) &&
            Objects.equals(contributionAmount, that.contributionAmount) &&
            Objects.equals(currentJackpotAmount, that.currentJackpotAmount) &&
            Objects.equals(createdAtDate, that.createdAtDate) &&
            Objects.equals(userId, that.userId) &&
            Objects.equals(betId, that.betId) &&
            Objects.equals(jackpotId, that.jackpotId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, stakeAmount, contributionAmount, currentJackpotAmount, createdAtDate, userId, betId, jackpotId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotContributionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalStakeAmount().map(f -> "stakeAmount=" + f + ", ").orElse("") +
            optionalContributionAmount().map(f -> "contributionAmount=" + f + ", ").orElse("") +
            optionalCurrentJackpotAmount().map(f -> "currentJackpotAmount=" + f + ", ").orElse("") +
            optionalCreatedAtDate().map(f -> "createdAtDate=" + f + ", ").orElse("") +
            optionalUserId().map(f -> "userId=" + f + ", ").orElse("") +
            optionalBetId().map(f -> "betId=" + f + ", ").orElse("") +
            optionalJackpotId().map(f -> "jackpotId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
