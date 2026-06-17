package com.sporty.jackpot.service;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.repository.JackpotRewardRepository;
import com.sporty.jackpot.service.criteria.JackpotRewardCriteria;
import com.sporty.jackpot.service.dto.JackpotRewardDTO;
import com.sporty.jackpot.service.mapper.JackpotRewardMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link JackpotReward} entities in the database.
 * The main input is a {@link JackpotRewardCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JackpotRewardDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JackpotRewardQueryService extends QueryService<JackpotReward> {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotRewardQueryService.class);

    private final JackpotRewardRepository jackpotRewardRepository;

    private final JackpotRewardMapper jackpotRewardMapper;

    public JackpotRewardQueryService(JackpotRewardRepository jackpotRewardRepository, JackpotRewardMapper jackpotRewardMapper) {
        this.jackpotRewardRepository = jackpotRewardRepository;
        this.jackpotRewardMapper = jackpotRewardMapper;
    }

    /**
     * Return a {@link Page} of {@link JackpotRewardDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JackpotRewardDTO> findByCriteria(JackpotRewardCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<JackpotReward> specification = createSpecification(criteria);
        return jackpotRewardRepository.findAll(specification, page).map(jackpotRewardMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JackpotRewardCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<JackpotReward> specification = createSpecification(criteria);
        return jackpotRewardRepository.count(specification);
    }

    /**
     * Function to convert {@link JackpotRewardCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<JackpotReward> createSpecification(JackpotRewardCriteria criteria) {
        Specification<JackpotReward> specification = Specification.allOf();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), JackpotReward_.id));
            }
            if (criteria.getJackpotRewardAmount() != null) {
                specification = specification.and(
                    buildRangeSpecification(criteria.getJackpotRewardAmount(), JackpotReward_.jackpotRewardAmount)
                );
            }
            if (criteria.getCreatedAtDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedAtDate(), JackpotReward_.createdAtDate));
            }
            if (criteria.getUserId() != null) {
                specification = specification.and(
                        buildRangeSpecification(criteria.getUserId(), JackpotReward_.user)
                );
            }
            if (criteria.getBetId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getBetId(), root -> root.join(JackpotReward_.bet, JoinType.LEFT).get(Bet_.id))
                );
            }
            if (criteria.getJackpotId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotId(), root -> root.join(JackpotReward_.jackpot, JoinType.LEFT).get(Jackpot_.id))
                );
            }
        }
        return specification;
    }
}
