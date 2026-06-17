package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.service.dto.*;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Bet} and its DTO {@link BetDTO}.
 */
@Mapper(componentModel = "spring")
public interface BetMapper extends EntityMapper<BetDTO, Bet> {
    @Mapping(target = "jackpot", source = "jackpot", qualifiedByName = "jackpotId")
    @Mapping(target = "jackpotContribution", source = "jackpotContribution", qualifiedByName = "jackpotContributionId")
    @Mapping(target = "jackpotReward", source = "jackpotReward", qualifiedByName = "jackpotRewardId")
    @Mapping(target = "user", source = "user")
    BetDTO toDto(Bet s);

    @Named("jackpotId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotDTO toDtoJackpotId(Jackpot jackpot);

    @Named("jackpotContributionId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotContributionDTO toDtoJackpotContributionId(JackpotContribution jackpotContribution);

    @Named("jackpotRewardId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotRewardDTO toDtoJackpotRewardId(JackpotReward jackpotReward);
}
