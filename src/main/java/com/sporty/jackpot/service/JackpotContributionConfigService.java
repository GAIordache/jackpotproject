package com.sporty.jackpot.service;

import com.sporty.jackpot.model.JackpotContributionConfig;
import com.sporty.jackpot.repository.JackpotContributionConfigRepository;
import com.sporty.jackpot.service.dto.JackpotContributionConfigDTO;
import com.sporty.jackpot.service.mapper.JackpotContributionConfigMapper;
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
 * Service Implementation for managing {@link com.sporty.jackpot.domain.JackpotContributionConfig}.
 */
@Service
@Transactional
public class JackpotContributionConfigService {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotContributionConfigService.class);

    private final JackpotContributionConfigRepository jackpotContributionConfigRepository;

    private final JackpotContributionConfigMapper jackpotContributionConfigMapper;

    public JackpotContributionConfigService(
        JackpotContributionConfigRepository jackpotContributionConfigRepository,
        JackpotContributionConfigMapper jackpotContributionConfigMapper
    ) {
        this.jackpotContributionConfigRepository = jackpotContributionConfigRepository;
        this.jackpotContributionConfigMapper = jackpotContributionConfigMapper;
    }

    /**
     * Save a jackpotContributionConfig.
     *
     * @param jackpotContributionConfigDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotContributionConfigDTO save(JackpotContributionConfigDTO jackpotContributionConfigDTO) {
        LOG.debug("Request to save JackpotContributionConfig : {}", jackpotContributionConfigDTO);
        JackpotContributionConfig jackpotContributionConfig = jackpotContributionConfigMapper.toEntity(jackpotContributionConfigDTO);
        jackpotContributionConfig = jackpotContributionConfigRepository.save(jackpotContributionConfig);
        return jackpotContributionConfigMapper.toDto(jackpotContributionConfig);
    }

    /**
     * Update a jackpotContributionConfig.
     *
     * @param jackpotContributionConfigDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotContributionConfigDTO update(JackpotContributionConfigDTO jackpotContributionConfigDTO) {
        LOG.debug("Request to update JackpotContributionConfig : {}", jackpotContributionConfigDTO);
        JackpotContributionConfig jackpotContributionConfig = jackpotContributionConfigMapper.toEntity(jackpotContributionConfigDTO);
        jackpotContributionConfig = jackpotContributionConfigRepository.save(jackpotContributionConfig);
        return jackpotContributionConfigMapper.toDto(jackpotContributionConfig);
    }

    /**
     * Partially update a jackpotContributionConfig.
     *
     * @param jackpotContributionConfigDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JackpotContributionConfigDTO> partialUpdate(JackpotContributionConfigDTO jackpotContributionConfigDTO) {
        LOG.debug("Request to partially update JackpotContributionConfig : {}", jackpotContributionConfigDTO);

        return jackpotContributionConfigRepository
            .findById(jackpotContributionConfigDTO.getId())
            .map(existingJackpotContributionConfig -> {
                jackpotContributionConfigMapper.partialUpdate(existingJackpotContributionConfig, jackpotContributionConfigDTO);

                return existingJackpotContributionConfig;
            })
            .map(jackpotContributionConfigRepository::save)
            .map(jackpotContributionConfigMapper::toDto);
    }

    /**
     *  Get all the jackpotContributionConfigs where Jackpot is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<JackpotContributionConfigDTO> findAllWhereJackpotIsNull() {
        LOG.debug("Request to get all jackpotContributionConfigs where Jackpot is null");
        return StreamSupport.stream(jackpotContributionConfigRepository.findAll().spliterator(), false)
            .filter(jackpotContributionConfig -> jackpotContributionConfig.getJackpot() == null)
            .map(jackpotContributionConfigMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one jackpotContributionConfig by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JackpotContributionConfigDTO> findOne(Long id) {
        LOG.debug("Request to get JackpotContributionConfig : {}", id);
        return jackpotContributionConfigRepository.findById(id).map(jackpotContributionConfigMapper::toDto);
    }

    /**
     * Delete the jackpotContributionConfig by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete JackpotContributionConfig : {}", id);
        jackpotContributionConfigRepository.deleteById(id);
    }
}
