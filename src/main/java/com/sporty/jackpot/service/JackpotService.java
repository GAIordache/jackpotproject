package com.sporty.jackpot.service;

import com.sporty.jackpot.model.Jackpot;
import com.sporty.jackpot.repository.JackpotRepository;
import com.sporty.jackpot.service.dto.BetDTO;
import com.sporty.jackpot.service.dto.JackpotDTO;
import com.sporty.jackpot.service.dto.JackpotRewardDTO;
import com.sporty.jackpot.service.mapper.JackpotMapper;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service Implementation for managing {@link com.sporty.jackpot.model.Jackpot}.
 */
@Service
@Transactional
public class JackpotService {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotService.class);

    private final JackpotRepository jackpotRepository;

    private final JackpotMapper jackpotMapper;


    public JackpotService(JackpotRepository jackpotRepository, JackpotMapper jackpotMapper) {
        this.jackpotRepository = jackpotRepository;
        this.jackpotMapper = jackpotMapper;
    }

    /**
     * Save a jackpot.
     *
     * @param jackpotDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotDTO save(JackpotDTO jackpotDTO) {
        LOG.debug("Request to save Jackpot : {}", jackpotDTO);
        Jackpot jackpot = jackpotMapper.toEntity(jackpotDTO);
        jackpot = jackpotRepository.save(jackpot);
        return jackpotMapper.toDto(jackpot);
    }

    /**
     * Update a jackpot.
     *
     * @param jackpotDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotDTO update(JackpotDTO jackpotDTO) {
        LOG.debug("Request to update Jackpot : {}", jackpotDTO);
        Jackpot jackpot = jackpotMapper.toEntity(jackpotDTO);
        jackpot = jackpotRepository.save(jackpot);
        return jackpotMapper.toDto(jackpot);
    }

    /**
     * Partially update a jackpot.
     *
     * @param jackpotDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JackpotDTO> partialUpdate(JackpotDTO jackpotDTO) {
        LOG.debug("Request to partially update Jackpot : {}", jackpotDTO);

        return jackpotRepository
            .findById(jackpotDTO.getId())
            .map(existingJackpot -> {
                jackpotMapper.partialUpdate(existingJackpot, jackpotDTO);

                return existingJackpot;
            })
            .map(jackpotRepository::save)
            .map(jackpotMapper::toDto);
    }

    /**
     * Get one jackpot by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JackpotDTO> findOne(Long id) {
        LOG.debug("Request to get Jackpot : {}", id);
        return jackpotRepository.findById(id).map(jackpotMapper::toDto);
    }

    /**
     * Get one jackpot by id with lock
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    public JackpotDTO findOneForUpdate(Long id) {
        return jackpotRepository.findByIdForUpdate(id)
                .map(jackpotMapper::toDto)
                .orElseThrow(() ->
                        new EntityNotFoundException("Jackpot not found"));
    }

    /**
     * Delete the jackpot by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Jackpot : {}", id);
        jackpotRepository.deleteById(id);
    }
}
