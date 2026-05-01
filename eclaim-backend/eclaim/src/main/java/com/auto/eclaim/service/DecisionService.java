package com.auto.eclaim.service;

import com.auto.eclaim.dto.AdjustorHistoryDTO;
import com.auto.eclaim.entity.Claim;
import com.auto.eclaim.entity.Decision;
import com.auto.eclaim.repository.ClaimRepository;
import com.auto.eclaim.repository.DecisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DecisionService {

    @Autowired
    private DecisionRepository decisionRepository;

    @Autowired
    private ClaimRepository claimRepository;

    public Decision decide(Long claimId, Long adjustorId, BigDecimal amount, String decisionType) {
        Claim claim = claimRepository.findById(claimId).orElseThrow();

        claim.setStatus(decisionType.equals("APPROVED") ? "APPROVED" : "REJECTED");
        claimRepository.save(claim);

        Decision d = decisionRepository
                .findByClaimId(claim.getId())
                .orElse(new Decision());


        d.setClaimId(claimId);
        d.setAdjustorId(adjustorId);
        d.setApprovedAmount(amount);
        d.setDecision(decisionType);

        return decisionRepository.save(d);
    }

    public List<Claim> getAllClaimsForAdjustor() {
        return claimRepository.findByStatus("ASSESSED");
    }

    public List<AdjustorHistoryDTO> getAdjustorHistory(Long adjustorId) {

        List<Decision> decisions =
                decisionRepository.findByAdjustorId(adjustorId);

        return decisions.stream().map(d -> {

            Claim claim = claimRepository.findById(d.getClaimId())
                    .orElse(null);

            return AdjustorHistoryDTO.builder()
                    .claimId(d.getClaimId())
                    .approvedAmount(d.getApprovedAmount())
                    .decision(d.getDecision())
                    .claimStatus(claim != null ? claim.getStatus() : "UNKNOWN")
                    .build();

        }).toList();
    }
}
