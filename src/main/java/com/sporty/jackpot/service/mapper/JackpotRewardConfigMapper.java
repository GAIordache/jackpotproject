package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.JackpotRewardConfig;
import com.sporty.jackpot.service.dto.JackpotRewardConfigDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link JackpotRewardConfig} and its DTO {@link JackpotRewardConfigDTO}.
 */
@Mapper(
        componentModel = "spring",
        uses = { RewardPercentageCurrentAmountTupleMapper.class }
)
public interface JackpotRewardConfigMapper
        extends EntityMapper<JackpotRewardConfigDTO, JackpotRewardConfig> {


    @Mapping(
            target = "rewardPercentageCurrentAmountTuples",
            source = "rewardPercentageCurrentAmountTuples"
    )
    JackpotRewardConfigDTO toDto(JackpotRewardConfig entity);


    @Mapping(
            target = "rewardPercentageCurrentAmountTuples",
            source = "rewardPercentageCurrentAmountTuples"
    )
    JackpotRewardConfig toEntity(JackpotRewardConfigDTO dto);
}