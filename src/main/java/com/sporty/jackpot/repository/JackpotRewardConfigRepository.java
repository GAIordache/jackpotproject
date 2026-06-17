package com.sporty.jackpot.repository;

import com.sporty.jackpot.model.JackpotRewardConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the JackpotRewardConfig entity.
 */
@SuppressWarnings("unused")
@Repository
public interface JackpotRewardConfigRepository
    extends JpaRepository<JackpotRewardConfig, Long>, JpaSpecificationExecutor<JackpotRewardConfig> {}
