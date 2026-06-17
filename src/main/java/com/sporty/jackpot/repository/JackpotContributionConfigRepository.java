package com.sporty.jackpot.repository;

import com.sporty.jackpot.model.JackpotContributionConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the JackpotContributionConfig entity.
 */
@SuppressWarnings("unused")
@Repository
public interface JackpotContributionConfigRepository
    extends JpaRepository<JackpotContributionConfig, Long>, JpaSpecificationExecutor<JackpotContributionConfig> {}
