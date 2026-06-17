package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.Jackpot;
import com.sporty.jackpot.model.JackpotContributionConfig;
import com.sporty.jackpot.model.JackpotRewardConfig;
import com.sporty.jackpot.service.dto.JackpotContributionConfigDTO;
import com.sporty.jackpot.service.dto.JackpotDTO;
import com.sporty.jackpot.service.dto.JackpotRewardConfigDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Jackpot} and its DTO {@link JackpotDTO}.
 */
@Mapper(componentModel = "spring")
public interface JackpotMapper extends EntityMapper<JackpotDTO, Jackpot> {
    @Mapping(target = "jackpotContributionConfig", source = "jackpotContributionConfig", qualifiedByName = "jackpotContributionConfigId")
    @Mapping(target = "jackpotRewardConfig", source = "jackpotRewardConfig", qualifiedByName = "jackpotRewardConfigId")
    JackpotDTO toDto(Jackpot s);

    @Named("jackpotContributionConfigId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotContributionConfigDTO toDtoJackpotContributionConfigId(JackpotContributionConfig jackpotContributionConfig);

    @Named("jackpotRewardConfigId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotRewardConfigDTO toDtoJackpotRewardConfigId(JackpotRewardConfig jackpotRewardConfig);
}
