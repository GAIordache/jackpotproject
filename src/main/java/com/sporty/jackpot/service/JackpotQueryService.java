package com.sporty.jackpot.service;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.repository.JackpotRepository;
import com.sporty.jackpot.service.criteria.JackpotCriteria;
import com.sporty.jackpot.service.dto.JackpotDTO;
import com.sporty.jackpot.service.mapper.JackpotMapper;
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
 * Service for executing complex queries for {@link Jackpot} entities in the database.
 * The main input is a {@link JackpotCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JackpotDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JackpotQueryService extends QueryService<Jackpot> {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotQueryService.class);

    private final JackpotRepository jackpotRepository;

    private final JackpotMapper jackpotMapper;

    public JackpotQueryService(JackpotRepository jackpotRepository, JackpotMapper jackpotMapper) {
        this.jackpotRepository = jackpotRepository;
        this.jackpotMapper = jackpotMapper;
    }

    /**
     * Return a {@link Page} of {@link JackpotDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JackpotDTO> findByCriteria(JackpotCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Jackpot> specification = createSpecification(criteria);
        return jackpotRepository.findAll(specification, page).map(jackpotMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JackpotCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Jackpot> specification = createSpecification(criteria);
        return jackpotRepository.count(specification);
    }

    /**
     * Function to convert {@link JackpotCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Jackpot> createSpecification(JackpotCriteria criteria) {
        Specification<Jackpot> specification = Specification.allOf();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Jackpot_.id));
            }
            if (criteria.getInitialPoolValue() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInitialPoolValue(), Jackpot_.initialPoolValue));
            }
            if (criteria.getCurrentJackpotAmount() != null) {
                specification = specification.and(
                    buildRangeSpecification(criteria.getCurrentJackpotAmount(), Jackpot_.currentJackpotAmount)
                );
            }
            if (criteria.getJackpotContributionConfigId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotContributionConfigId(), root ->
                        root.join(Jackpot_.jackpotContributionConfig, JoinType.LEFT).get(JackpotContributionConfig_.id)
                    )
                );
            }
            if (criteria.getJackpotRewardConfigId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotRewardConfigId(), root ->
                        root.join(Jackpot_.jackpotRewardConfig, JoinType.LEFT).get(JackpotRewardConfig_.id)
                    )
                );
            }
            if (criteria.getJackpotContributionId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotContributionId(), root ->
                        root.join(Jackpot_.jackpotContributions, JoinType.LEFT).get(JackpotContribution_.id)
                    )
                );
            }
            if (criteria.getJackpotRewardId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotRewardId(), root ->
                        root.join(Jackpot_.jackpotRewards, JoinType.LEFT).get(JackpotReward_.id)
                    )
                );
            }
        }
        return specification;
    }
}
