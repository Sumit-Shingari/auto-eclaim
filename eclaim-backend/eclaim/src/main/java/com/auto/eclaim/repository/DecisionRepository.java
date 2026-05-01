package com.auto.eclaim.repository;

import com.auto.eclaim.entity.Decision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DecisionRepository extends JpaRepository<Decision, Long> {

    Optional<Decision> findByClaimId(Long claimId);

    List<Decision> findByAdjustorId(Long adjustorId);
}
