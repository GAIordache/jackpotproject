package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.ContributionPercentageCurrentAmountTuple;
import com.sporty.jackpot.service.dto.ContributionPercentageCurrentAmountTupleDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ContributionPercentageCurrentAmountTuple} and its DTO {@link ContributionPercentageCurrentAmountTupleDTO}.
 */
@Mapper(componentModel = "spring")
public interface ContributionPercentageCurrentAmountTupleMapper
        extends EntityMapper<
        ContributionPercentageCurrentAmountTupleDTO,
        ContributionPercentageCurrentAmountTuple> {


    @Mapping(
            target = "jackpotContributionConfigId",
            source = "jackpotContributionConfig.id"
    )
    ContributionPercentageCurrentAmountTupleDTO toDto(
            ContributionPercentageCurrentAmountTuple entity
    );


    @Mapping(
            target = "jackpotContributionConfig.id",
            source = "jackpotContributionConfigId"
    )
    ContributionPercentageCurrentAmountTuple toEntity(
            ContributionPercentageCurrentAmountTupleDTO dto
    );
}