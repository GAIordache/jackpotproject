package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.JackpotContributionConfig;
import com.sporty.jackpot.service.dto.JackpotContributionConfigDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link JackpotContributionConfig} and its DTO {@link JackpotContributionConfigDTO}.
 */
@Mapper(
        componentModel = "spring",
        uses = { ContributionPercentageCurrentAmountTupleMapper.class }
)
public interface JackpotContributionConfigMapper
        extends EntityMapper<JackpotContributionConfigDTO, JackpotContributionConfig> {


    @Mapping(
            target = "contributionPercentageCurrentAmountTuples",
            source = "contributionPercentageCurrentAmountTuples"
    )
    JackpotContributionConfigDTO toDto(JackpotContributionConfig entity);


    @Mapping(
            target = "contributionPercentageCurrentAmountTuples",
            source = "contributionPercentageCurrentAmountTuples"
    )
    JackpotContributionConfig toEntity(JackpotContributionConfigDTO dto);
}