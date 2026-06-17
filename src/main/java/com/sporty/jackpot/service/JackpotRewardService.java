package com.sporty.jackpot.service;

import com.sporty.jackpot.model.JackpotReward;
import com.sporty.jackpot.repository.JackpotRewardRepository;
import com.sporty.jackpot.service.dto.JackpotRewardDTO;
import com.sporty.jackpot.service.mapper.JackpotRewardMapper;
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
 * Service Implementation for managing {@link com.sporty.jackpot.model.JackpotReward}.
 */
@Service
@Transactional
public class JackpotRewardService {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotRewardService.class);

    private final JackpotRewardRepository jackpotRewardRepository;

    private final JackpotRewardMapper jackpotRewardMapper;

    public JackpotRewardService(JackpotRewardRepository jackpotRewardRepository, JackpotRewardMapper jackpotRewardMapper) {
        this.jackpotRewardRepository = jackpotRewardRepository;
        this.jackpotRewardMapper = jackpotRewardMapper;
    }

    /**
     * Save a jackpotReward.
     *
     * @param jackpotRewardDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotRewardDTO save(JackpotRewardDTO jackpotRewardDTO) {
        LOG.debug("Request to save JackpotReward : {}", jackpotRewardDTO);
        JackpotReward jackpotReward = jackpotRewardMapper.toEntity(jackpotRewardDTO);
        jackpotReward = jackpotRewardRepository.save(jackpotReward);
        return jackpotRewardMapper.toDto(jackpotReward);
    }

    /**
     * Update a jackpotReward.
     *
     * @param jackpotRewardDTO the entity to save.
     * @return the persisted entity.
     */
    public JackpotRewardDTO update(JackpotRewardDTO jackpotRewardDTO) {
        LOG.debug("Request to update JackpotReward : {}", jackpotRewardDTO);
        JackpotReward jackpotReward = jackpotRewardMapper.toEntity(jackpotRewardDTO);
        jackpotReward = jackpotRewardRepository.save(jackpotReward);
        return jackpotRewardMapper.toDto(jackpotReward);
    }

    /**
     * Partially update a jackpotReward.
     *
     * @param jackpotRewardDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<JackpotRewardDTO> partialUpdate(JackpotRewardDTO jackpotRewardDTO) {
        LOG.debug("Request to partially update JackpotReward : {}", jackpotRewardDTO);

        return jackpotRewardRepository
            .findById(jackpotRewardDTO.getId())
            .map(existingJackpotReward -> {
                jackpotRewardMapper.partialUpdate(existingJackpotReward, jackpotRewardDTO);

                return existingJackpotReward;
            })
            .map(jackpotRewardRepository::save)
            .map(jackpotRewardMapper::toDto);
    }

    /**
     *  Get all the jackpotRewards where Bet is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<JackpotRewardDTO> findAllWhereBetIsNull() {
        LOG.debug("Request to get all jackpotRewards where Bet is null");
        return StreamSupport.stream(jackpotRewardRepository.findAll().spliterator(), false)
            .filter(jackpotReward -> jackpotReward.getBet() == null)
            .map(jackpotRewardMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one jackpotReward by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<JackpotRewardDTO> findOne(Long id) {
        LOG.debug("Request to get JackpotReward : {}", id);
        return jackpotRewardRepository.findById(id).map(jackpotRewardMapper::toDto);
    }

    /**
     * Delete the jackpotReward by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete JackpotReward : {}", id);
        jackpotRewardRepository.deleteById(id);
    }
}
