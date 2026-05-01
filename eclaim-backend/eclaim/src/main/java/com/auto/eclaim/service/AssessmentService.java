package com.auto.eclaim.service;

import com.auto.eclaim.dto.SurveyorHistoryDTO;
import com.auto.eclaim.entity.Assessment;
import com.auto.eclaim.entity.Claim;
import com.auto.eclaim.repository.AssessmentRepository;
import com.auto.eclaim.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AssessmentService {

    @Autowired
    private AssessmentRepository assessmentRepository;

    @Autowired
    private ClaimRepository claimRepository;

    public Assessment submitAssessment(Long claimId, Long surveyorId, String damage, BigDecimal amount) {
        Claim claim = claimRepository.findById(claimId).orElseThrow();

        claim.setStatus("ASSESSED");
        claimRepository.save(claim);

        Assessment a = new Assessment();
        a.setClaimId(claimId);
        a.setSurveyorId(surveyorId);
        a.setDamageDescription(damage);
        a.setEstimatedAmount(amount);

        return assessmentRepository.save(a);
    }

    public List<Claim> getAllClaimsForSurveyor() {
        return claimRepository.findByStatusIn(List.of("CREATED", "ASSIGNED"));
    }

    public List<SurveyorHistoryDTO> getSurveyorHistory(Long surveyorId) {

        List<Assessment> assessments =
                assessmentRepository.findBySurveyorId(surveyorId);

        return assessments.stream().map(a -> {

            Claim claim = claimRepository.findById(a.getClaimId())
                    .orElse(null);

            return SurveyorHistoryDTO.builder()
                    .claimId(a.getClaimId())
                    .damageDescription(a.getDamageDescription())
                    .estimatedAmount(a.getEstimatedAmount())
                    .claimStatus(claim != null ? claim.getStatus() : "UNKNOWN")
                    .build();

        }).toList();
    }

}
