package com.sporty.jackpot.service.mapper;

import com.sporty.jackpot.model.Jackpot;
import com.sporty.jackpot.model.JackpotContribution;
import com.sporty.jackpot.service.dto.JackpotContributionDTO;
import com.sporty.jackpot.service.dto.JackpotDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link JackpotContribution} and its DTO {@link JackpotContributionDTO}.
 */
@Mapper(componentModel = "spring")
public interface JackpotContributionMapper extends EntityMapper<JackpotContributionDTO, JackpotContribution> {
    @Mapping(target = "user", source = "user")
    @Mapping(target = "betId", source = "bet.id")
    @Mapping(target = "jackpotId", source = "jackpot.id")
    JackpotContributionDTO toDto(JackpotContribution s);

    @Mapping(target = "jackpot.id", source = "jackpotId")
    @Mapping(target = "bet.id", source = "betId")
    JackpotContribution toEntity(JackpotContributionDTO dto);

    @Named("jackpotId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    JackpotDTO toDtoJackpotId(Jackpot jackpot);
}
