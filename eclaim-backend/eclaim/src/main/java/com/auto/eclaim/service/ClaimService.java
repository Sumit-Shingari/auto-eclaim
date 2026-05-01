package com.auto.eclaim.service;

import com.auto.eclaim.dto.ClaimDetailsResponse;
import com.auto.eclaim.entity.Assessment;
import com.auto.eclaim.entity.Claim;
import com.auto.eclaim.entity.Decision;
import com.auto.eclaim.repository.AssessmentRepository;
import com.auto.eclaim.repository.ClaimRepository;
import com.auto.eclaim.repository.DecisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    @Autowired
    private AssessmentRepository assessmentRepository;

    @Autowired
    private DecisionRepository decisionRepository;

    public Claim createClaim(Long userId, String description) {
        Claim claim = new Claim();
        claim.setClaimNumber(UUID.randomUUID().toString());
        claim.setCustomerId(userId);
        claim.setDescription(description);
        claim.setStatus("CREATED");
        claim.setCreatedAt(LocalDateTime.now());

        return claimRepository.save(claim);
    }

    public List<Claim> getClaimsByCustomer(Long customerId) {
        return claimRepository.findByCustomerId(customerId);
    }

    public Claim getClaimById(Long id) {
        return claimRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Claim not found with id: " + id));
    }

    public ClaimDetailsResponse getClaimById(Long claimId, Long userId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        Assessment assessment = assessmentRepository
                .findByClaimId(claimId)
                .orElse(null);

        Decision decision = decisionRepository
                .findByClaimId(claimId)
                .orElse(null);

        return mapToDTO(claim, assessment, decision);
    }

    private ClaimDetailsResponse mapToDTO(
            Claim claim,
            Assessment assessment,
            Decision decision
    ) {

        ClaimDetailsResponse.AssessmentDTO assessmentDTO = null;
        if (assessment != null) {
            assessmentDTO = ClaimDetailsResponse.AssessmentDTO.builder()
                    .damageDescription(assessment.getDamageDescription())
                    .estimatedAmount(assessment.getEstimatedAmount())
                    .build();
        }

        ClaimDetailsResponse.DecisionDTO decisionDTO = null;
        if (decision != null) {
            decisionDTO = ClaimDetailsResponse.DecisionDTO.builder()
                    .approvedAmount(decision.getApprovedAmount())
                    .decision(decision.getDecision())
                    .build();
        }

        return ClaimDetailsResponse.builder()
                .id(claim.getId())
                .claimNumber(claim.getClaimNumber())
                .description(claim.getDescription())
                .status(claim.getStatus())
                .createdAt(claim.getCreatedAt())
                .updatedAt(claim.getUpdatedAt())
                .assessment(assessmentDTO)
                .decision(decisionDTO)
                .build();
    }
}
