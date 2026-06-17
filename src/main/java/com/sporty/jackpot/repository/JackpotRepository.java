package com.sporty.jackpot.repository;

import com.sporty.jackpot.model.Jackpot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for the Jackpot entity.
 */
@SuppressWarnings("unused")
@Repository
public interface JackpotRepository extends JpaRepository<Jackpot, Long>, JpaSpecificationExecutor<Jackpot> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select j from Jackpot j where j.id = :id")
    Optional<Jackpot> findByIdForUpdate(Long id);
}
