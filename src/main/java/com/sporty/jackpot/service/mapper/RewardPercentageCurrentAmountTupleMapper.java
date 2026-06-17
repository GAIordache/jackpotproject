package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.RewardPercentageCurrentAmountTuple;
import com.sporty.jackpot.service.dto.RewardPercentageCurrentAmountTupleDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RewardPercentageCurrentAmountTuple} and its DTO {@link RewardPercentageCurrentAmountTupleDTO}.
 */
@Mapper(componentModel = "spring")
public interface RewardPercentageCurrentAmountTupleMapper
        extends EntityMapper<
        RewardPercentageCurrentAmountTupleDTO,
        RewardPercentageCurrentAmountTuple> {


    @Mapping(
            target = "jackpotRewardConfigId",
            source = "jackpotRewardConfig.id"
    )
    RewardPercentageCurrentAmountTupleDTO toDto(
            RewardPercentageCurrentAmountTuple entity
    );


    @Mapping(
            target = "jackpotRewardConfig.id",
            source = "jackpotRewardConfigId"
    )
    RewardPercentageCurrentAmountTuple toEntity(
            RewardPercentageCurrentAmountTupleDTO dto
    );
}
