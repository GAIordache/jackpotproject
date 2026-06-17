package com.sporty.jackpot.service;

import com.sporty.jackpot.model.JackpotContribution;
import com.sporty.jackpot.repository.JackpotContributionRepository;
import com.sporty.jackpot.service.dto.JackpotContributionDTO;
import com.sporty.jackpot.service.mapper.JackpotContributionMapper;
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
 * Service Implementation for managing {@link com.sporty.jackpot.model.JackpotContribution}.
 */
@Service
@Transactional
public class JackpotContributionService {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotContributionService.class);

    private final JackpotContributionRepository jackpotContributionRepository;

    private final JackpotContributionMapper jackpotContributionMapper;

    public JackpotContributionService(
        JackpotContributionRepository jackpotContributionRepository,
        JackpotContributionMapper jackpotContributionMapper
    ) {
        this.jackpotContributionRepository = jackpotContributionRepository;
        this.jackpotContributionMapper = jackpotContributionMapper;
    }

    /**
     * Save a jackpotContribution.
     *
     * @param jackpotContributionDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotContributionDTO save(JackpotContributionDTO jackpotContributionDTO) {
        LOG.debug("Request to save JackpotContribution : {}", jackpotContributionDTO);
        JackpotContribution jackpotContribution = jackpotContributionMapper.toEntity(jackpotContributionDTO);
        jackpotContribution = jackpotContributionRepository.save(jackpotContribution);
        return jackpotContributionMapper.toDto(jackpotContribution);
    }

    /**
     * Update a jackpotContribution.
     *
     * @param jackpotContributionDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotContributionDTO update(JackpotContributionDTO jackpotContributionDTO) {
        LOG.debug("Request to update JackpotContribution : {}", jackpotContributionDTO);
        JackpotContribution jackpotContribution = jackpotContributionMapper.toEntity(jackpotContributionDTO);
        jackpotContribution = jackpotContributionRepository.save(jackpotContribution);
        return jackpotContributionMapper.toDto(jackpotContribution);
    }

    /**
     * Partially update a jackpotContribution.
     *
     * @param jackpotContributionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JackpotContributionDTO> partialUpdate(JackpotContributionDTO jackpotContributionDTO) {
        LOG.debug("Request to partially update JackpotContribution : {}", jackpotContributionDTO);

        return jackpotContributionRepository
            .findById(jackpotContributionDTO.getId())
            .map(existingJackpotContribution -> {
                jackpotContributionMapper.partialUpdate(existingJackpotContribution, jackpotContributionDTO);

                return existingJackpotContribution;
            })
            .map(jackpotContributionRepository::save)
            .map(jackpotContributionMapper::toDto);
    }

    /**
     *  Get all the jackpotContributions where Bet is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<JackpotContributionDTO> findAllWhereBetIsNull() {
        LOG.debug("Request to get all jackpotContributions where Bet is null");
        return StreamSupport.stream(jackpotContributionRepository.findAll().spliterator(), false)
            .filter(jackpotContribution -> jackpotContribution.getBet() == null)
            .map(jackpotContributionMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one jackpotContribution by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JackpotContributionDTO> findOne(Long id) {
        LOG.debug("Request to get JackpotContribution : {}", id);
        return jackpotContributionRepository.findById(id).map(jackpotContributionMapper::toDto);
    }

    /**
     * Delete the jackpotContribution by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete JackpotContribution : {}", id);
        jackpotContributionRepository.deleteById(id);
    }
}
