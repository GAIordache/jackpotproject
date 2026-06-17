package com.sporty.jackpot.repository;

import com.sporty.jackpot.model.JackpotContribution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the JackpotContribution entity.
 */
@SuppressWarnings("unused")
@Repository
public interface JackpotContributionRepository
    extends JpaRepository<JackpotContribution, Long>, JpaSpecificationExecutor<JackpotContribution> {}
