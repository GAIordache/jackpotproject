package com.sporty.jackpot.repository;

import com.sporty.jackpot.model.JackpotReward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the JackpotReward entity.
 */
@SuppressWarnings("unused")
@Repository
public interface JackpotRewardRepository extends JpaRepository<JackpotReward, Long>, JpaSpecificationExecutor<JackpotReward> {}
