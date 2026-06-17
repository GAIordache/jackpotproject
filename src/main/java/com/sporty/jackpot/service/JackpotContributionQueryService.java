package com.sporty.jackpot.service;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.repository.JackpotContributionRepository;
import com.sporty.jackpot.service.criteria.JackpotContributionCriteria;
import com.sporty.jackpot.service.dto.JackpotContributionDTO;
import com.sporty.jackpot.service.mapper.JackpotContributionMapper;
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
 * Service for executing complex queries for {@link JackpotContribution} entities in the database.
 * The main input is a {@link JackpotContributionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JackpotContributionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JackpotContributionQueryService extends QueryService<JackpotContribution> {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotContributionQueryService.class);

    private final JackpotContributionRepository jackpotContributionRepository;

    private final JackpotContributionMapper jackpotContributionMapper;

    public JackpotContributionQueryService(
        JackpotContributionRepository jackpotContributionRepository,
        JackpotContributionMapper jackpotContributionMapper
    ) {
        this.jackpotContributionRepository = jackpotContributionRepository;
        this.jackpotContributionMapper = jackpotContributionMapper;
    }

    /**
     * Return a {@link Page} of {@link JackpotContributionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JackpotContributionDTO> findByCriteria(JackpotContributionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<JackpotContribution> specification = createSpecification(criteria);
        return jackpotContributionRepository.findAll(specification, page).map(jackpotContributionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JackpotContributionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<JackpotContribution> specification = createSpecification(criteria);
        return jackpotContributionRepository.count(specification);
    }

    /**
     * Function to convert {@link JackpotContributionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<JackpotContribution> createSpecification(JackpotContributionCriteria criteria) {
        Specification<JackpotContribution> specification = Specification.allOf();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), JackpotContribution_.id));
            }
            if (criteria.getStakeAmount() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getStakeAmount(), JackpotContribution_.stakeAmount));
            }
            if (criteria.getContributionAmount() != null) {
                specification = specification.and(
                    buildRangeSpecification(criteria.getContributionAmount(), JackpotContribution_.contributionAmount)
                );
            }
            if (criteria.getCurrentJackpotAmount() != null) {
                specification = specification.and(
                    buildRangeSpecification(criteria.getCurrentJackpotAmount(), JackpotContribution_.currentJackpotAmount)
                );
            }
            if (criteria.getCreatedAtDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedAtDate(), JackpotContribution_.createdAtDate));
            }
            if (criteria.getUserId() != null) {
                specification = specification.and(
                        buildRangeSpecification(criteria.getUserId(), JackpotContribution_.user)
                );
            }
            if (criteria.getBetId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getBetId(), root -> root.join(JackpotContribution_.bet, JoinType.LEFT).get(Bet_.id))
                );
            }
            if (criteria.getJackpotId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotId(), root ->
                        root.join(JackpotContribution_.jackpot, JoinType.LEFT).get(Jackpot_.id)
                    )
                );
            }
        }
        return specification;
    }
}
