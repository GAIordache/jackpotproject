package com.sporty.jackpot.service;

import com.sporty.jackpot.model.JackpotRewardConfig;
import com.sporty.jackpot.repository.JackpotRewardConfigRepository;
import com.sporty.jackpot.service.dto.JackpotRewardConfigDTO;
import com.sporty.jackpot.service.mapper.JackpotRewardConfigMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Service Implementation for managing {@link com.sporty.jackpot.model.JackpotRewardConfig}.
 */
@Service
@Transactional
public class JackpotRewardConfigService {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotRewardConfigService.class);

    private final JackpotRewardConfigRepository jackpotRewardConfigRepository;

    private final JackpotRewardConfigMapper jackpotRewardConfigMapper;

    public JackpotRewardConfigService(
        JackpotRewardConfigRepository jackpotRewardConfigRepository,
        JackpotRewardConfigMapper jackpotRewardConfigMapper
    ) {
        this.jackpotRewardConfigRepository = jackpotRewardConfigRepository;
        this.jackpotRewardConfigMapper = jackpotRewardConfigMapper;
    }

    /**
     * Save a jackpotRewardConfig.
     *
     * @param jackpotRewardConfigDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotRewardConfigDTO save(JackpotRewardConfigDTO jackpotRewardConfigDTO) {
        LOG.debug("Request to save JackpotRewardConfig : {}", jackpotRewardConfigDTO);
        JackpotRewardConfig jackpotRewardConfig = jackpotRewardConfigMapper.toEntity(jackpotRewardConfigDTO);
        jackpotRewardConfig = jackpotRewardConfigRepository.save(jackpotRewardConfig);
        return jackpotRewardConfigMapper.toDto(jackpotRewardConfig);
    }

    /**
     * Update a jackpotRewardConfig.
     *
     * @param jackpotRewardConfigDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotRewardConfigDTO update(JackpotRewardConfigDTO jackpotRewardConfigDTO) {
        LOG.debug("Request to update JackpotRewardConfig : {}", jackpotRewardConfigDTO);
        JackpotRewardConfig jackpotRewardConfig = jackpotRewardConfigMapper.toEntity(jackpotRewardConfigDTO);
        jackpotRewardConfig = jackpotRewardConfigRepository.save(jackpotRewardConfig);
        return jackpotRewardConfigMapper.toDto(jackpotRewardConfig);
    }

    /**
     * Partially update a jackpotRewardConfig.
     *
     * @param jackpotRewardConfigDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JackpotRewardConfigDTO> partialUpdate(JackpotRewardConfigDTO jackpotRewardConfigDTO) {
        LOG.debug("Request to partially update JackpotRewardConfig : {}", jackpotRewardConfigDTO);

        return jackpotRewardConfigRepository
            .findById(jackpotRewardConfigDTO.getId())
            .map(existingJackpotRewardConfig -> {
                jackpotRewardConfigMapper.partialUpdate(existingJackpotRewardConfig, jackpotRewardConfigDTO);

                return existingJackpotRewardConfig;
            })
            .map(jackpotRewardConfigRepository::save)
            .map(jackpotRewardConfigMapper::toDto);
    }

    /**
     *  Get all the jackpotRewardConfigs where Jackpot is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<JackpotRewardConfigDTO> findAllWhereJackpotIsNull() {
        LOG.debug("Request to get all jackpotRewardConfigs where Jackpot is null");
        return StreamSupport.stream(jackpotRewardConfigRepository.findAll().spliterator(), false)
            .filter(jackpotRewardConfig -> jackpotRewardConfig.getJackpot() == null)
            .map(jackpotRewardConfigMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one jackpotRewardConfig by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JackpotRewardConfigDTO> findOne(Long id) {
        LOG.debug("Request to get JackpotRewardConfig : {}", id);
        return jackpotRewardConfigRepository.findById(id).map(jackpotRewardConfigMapper::toDto);
    }

    /**
     * Delete the jackpotRewardConfig by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete JackpotRewardConfig : {}", id);
        jackpotRewardConfigRepository.deleteById(id);
    }
}
