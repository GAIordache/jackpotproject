package com.sporty.jackpot.service.criteria;

import com.sporty.jackpot.model.enumeration.ConfigurationType;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;

/**
 * Criteria class for the {@link com.sporty.jackpot.model.JackpotRewardConfig} entity. This class is used
 * in {@link com.sporty.jackpot.controller.JackpotRewardConfigResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /jackpot-reward-configs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class JackpotRewardConfigCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ConfigurationType
     */
    public static class ConfigurationTypeFilter extends Filter<ConfigurationType> {

        public ConfigurationTypeFilter() {}

        public ConfigurationTypeFilter(ConfigurationTypeFilter filter) {
            super(filter);
        }

        @Override
        public ConfigurationTypeFilter copy() {
            return new ConfigurationTypeFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private ConfigurationTypeFilter type;

    private LongFilter jackpotId;

    private Boolean distinct;

    public JackpotRewardConfigCriteria() {}

    public JackpotRewardConfigCriteria(JackpotRewardConfigCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.type = other.optionalType().map(ConfigurationTypeFilter::copy).orElse(null);
        this.jackpotId = other.optionalJackpotId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public JackpotRewardConfigCriteria copy() {
        return new JackpotRewardConfigCriteria(this);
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

    public ConfigurationTypeFilter getType() {
        return type;
    }

    public Optional<ConfigurationTypeFilter> optionalType() {
        return Optional.ofNullable(type);
    }

    public ConfigurationTypeFilter type() {
        if (type == null) {
            setType(new ConfigurationTypeFilter());
        }
        return type;
    }

    public void setType(ConfigurationTypeFilter type) {
        this.type = type;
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
        final JackpotRewardConfigCriteria that = (JackpotRewardConfigCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(type, that.type) &&
            Objects.equals(jackpotId, that.jackpotId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, jackpotId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "JackpotRewardConfigCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalType().map(f -> "type=" + f + ", ").orElse("") +
            optionalJackpotId().map(f -> "jackpotId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
