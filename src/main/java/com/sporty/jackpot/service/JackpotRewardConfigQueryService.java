package com.sporty.jackpot.service;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.repository.JackpotRewardConfigRepository;
import com.sporty.jackpot.service.criteria.JackpotRewardConfigCriteria;
import com.sporty.jackpot.service.dto.JackpotRewardConfigDTO;
import com.sporty.jackpot.service.mapper.JackpotRewardConfigMapper;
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
 * Service for executing complex queries for {@link JackpotRewardConfig} entities in the database.
 * The main input is a {@link JackpotRewardConfigCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link JackpotRewardConfigDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class JackpotRewardConfigQueryService extends QueryService<JackpotRewardConfig> {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotRewardConfigQueryService.class);

    private final JackpotRewardConfigRepository jackpotRewardConfigRepository;

    private final JackpotRewardConfigMapper jackpotRewardConfigMapper;

    public JackpotRewardConfigQueryService(
        JackpotRewardConfigRepository jackpotRewardConfigRepository,
        JackpotRewardConfigMapper jackpotRewardConfigMapper
    ) {
        this.jackpotRewardConfigRepository = jackpotRewardConfigRepository;
        this.jackpotRewardConfigMapper = jackpotRewardConfigMapper;
    }

    /**
     * Return a {@link Page} of {@link JackpotRewardConfigDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<JackpotRewardConfigDTO> findByCriteria(JackpotRewardConfigCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<JackpotRewardConfig> specification = createSpecification(criteria);
        return jackpotRewardConfigRepository.findAll(specification, page).map(jackpotRewardConfigMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(JackpotRewardConfigCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<JackpotRewardConfig> specification = createSpecification(criteria);
        return jackpotRewardConfigRepository.count(specification);
    }

    /**
     * Function to convert {@link JackpotRewardConfigCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<JackpotRewardConfig> createSpecification(JackpotRewardConfigCriteria criteria) {
        Specification<JackpotRewardConfig> specification = Specification.allOf();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), JackpotRewardConfig_.id));
            }
            if (criteria.getType() != null) {
                specification = specification.and(buildSpecification(criteria.getType(), JackpotRewardConfig_.type));
            }
            if (criteria.getJackpotId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotId(), root ->
                        root.join(JackpotRewardConfig_.jackpot, JoinType.LEFT).get(Jackpot_.id)
                    )
                );
            }
        }
        return specification;
    }
}
