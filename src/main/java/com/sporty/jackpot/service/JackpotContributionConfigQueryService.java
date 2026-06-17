package com.sporty.jackpot.service;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.repository.JackpotContributionConfigRepository;
import com.sporty.jackpot.service.criteria.JackpotContributionConfigCriteria;
import com.sporty.jackpot.service.dto.JackpotContributionConfigDTO;
import com.sporty.jackpot.service.mapper.JackpotContributionConfigMapper;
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
 * Service for executing complex queries for {@link JackpotContributionConfig} entities in the database.
 * The main input is a {@link JackpotContributionConfigCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JackpotContributionConfigDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JackpotContributionConfigQueryService extends QueryService<JackpotContributionConfig> {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotContributionConfigQueryService.class);

    private final JackpotContributionConfigRepository jackpotContributionConfigRepository;

    private final JackpotContributionConfigMapper jackpotContributionConfigMapper;

    public JackpotContributionConfigQueryService(
        JackpotContributionConfigRepository jackpotContributionConfigRepository,
        JackpotContributionConfigMapper jackpotContributionConfigMapper
    ) {
        this.jackpotContributionConfigRepository = jackpotContributionConfigRepository;
        this.jackpotContributionConfigMapper = jackpotContributionConfigMapper;
    }

    /**
     * Return a {@link Page} of {@link JackpotContributionConfigDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JackpotContributionConfigDTO> findByCriteria(JackpotContributionConfigCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<JackpotContributionConfig> specification = createSpecification(criteria);
        return jackpotContributionConfigRepository.findAll(specification, page).map(jackpotContributionConfigMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JackpotContributionConfigCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<JackpotContributionConfig> specification = createSpecification(criteria);
        return jackpotContributionConfigRepository.count(specification);
    }

    /**
     * Function to convert {@link JackpotContributionConfigCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<JackpotContributionConfig> createSpecification(JackpotContributionConfigCriteria criteria) {
        Specification<JackpotContributionConfig> specification = Specification.allOf();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), JackpotContributionConfig_.id));
            }
            if (criteria.getType() != null) {
                specification = specification.and(buildSpecification(criteria.getType(), JackpotContributionConfig_.type));
            }
            if (criteria.getJackpotId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotId(), root ->
                        root.join(JackpotContributionConfig_.jackpot, JoinType.LEFT).get(Jackpot_.id)
                    )
                );
            }
        }
        return specification;
    }
}
