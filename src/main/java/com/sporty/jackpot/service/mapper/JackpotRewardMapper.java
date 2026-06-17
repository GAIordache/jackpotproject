package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.Jackpot;
import com.sporty.jackpot.model.JackpotReward;
import com.sporty.jackpot.service.dto.JackpotDTO;
import com.sporty.jackpot.service.dto.JackpotRewardDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link JackpotReward} and its DTO {@link JackpotRewardDTO}.
 */
@Mapper(componentModel = "spring")
public interface JackpotRewardMapper extends EntityMapper<JackpotRewardDTO, JackpotReward> {
    @Mapping(target = "user", source = "user")
    @Mapping(target = "betId", source = "bet.id")
    @Mapping(target = "jackpotId", source = "jackpot.id")
    JackpotRewardDTO toDto(JackpotReward s);

    @Mapping(target = "jackpot.id", source = "jackpotId")
    @Mapping(target = "bet.id", source = "betId")
    JackpotReward toEntity(JackpotRewardDTO dto);

    @Named("jackpotId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotDTO toDtoJackpotId(Jackpot jackpot);
}
