package com.sporty.jackpot.service;

import com.sporty.jackpot.model.*;
import com.sporty.jackpot.repository.BetRepository;
import com.sporty.jackpot.service.criteria.BetCriteria;
import com.sporty.jackpot.service.dto.BetDTO;
import com.sporty.jackpot.service.mapper.BetMapper;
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
 * Service for executing complex queries for {@link Bet} entities in the database.
 * The main input is a {@link BetCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link BetDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class BetQueryService extends QueryService<Bet> {

    private static final Logger LOG = LoggerFactory.getLogger(BetQueryService.class);

    private final BetRepository betRepository;

    private final BetMapper betMapper;

    public BetQueryService(BetRepository betRepository, BetMapper betMapper) {
        this.betRepository = betRepository;
        this.betMapper = betMapper;
    }

    /**
     * Return a {@link Page} of {@link BetDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<BetDTO> findByCriteria(BetCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Bet> specification = createSpecification(criteria);
        return betRepository.findAll(specification, page).map(betMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(BetCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Bet> specification = createSpecification(criteria);
        return betRepository.count(specification);
    }

    /**
     * Function to convert {@link BetCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Bet> createSpecification(BetCriteria criteria) {
        Specification<Bet> specification = Specification.allOf();
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Bet_.id));
            }
            if (criteria.getBetAmount() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getBetAmount(), Bet_.betAmount));
            }
            if (criteria.getJackpotId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotId(), root -> root.join(Bet_.jackpot, JoinType.LEFT).get(Jackpot_.id))
                );
            }
            if (criteria.getJackpotContributionId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotContributionId(), root ->
                        root.join(Bet_.jackpotContribution, JoinType.LEFT).get(JackpotContribution_.id)
                    )
                );
            }
            if (criteria.getJackpotRewardId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getJackpotRewardId(), root ->
                        root.join(Bet_.jackpotReward, JoinType.LEFT).get(JackpotReward_.id)
                    )
                );
            }
            if (criteria.getUserId() != null) {
                specification = specification.and(
                        buildRangeSpecification(criteria.getUserId(), Bet_.user)
                );
            }
        }
        return specification;
    }
}
