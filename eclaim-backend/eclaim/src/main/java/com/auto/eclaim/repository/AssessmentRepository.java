package com.auto.eclaim.repository;

import com.auto.eclaim.entity.Assessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentRepository extends JpaRepository<Assessment, Long> {

    Optional<Assessment> findByClaimId(Long claimId);

    List<Assessment> findBySurveyorId(Long surveyorId);
}
