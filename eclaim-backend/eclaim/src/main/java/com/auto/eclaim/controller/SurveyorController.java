package com.auto.eclaim.controller;

import com.auto.eclaim.dto.AssessmentRequestDTO;
import com.auto.eclaim.entity.Assessment;
import com.auto.eclaim.service.AssessmentService;
import com.auto.eclaim.utils.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/surveyor")
public class SurveyorController {

    @Autowired
    private AssessmentService assessmentService;

    @GetMapping("/claims")
    @PreAuthorize("hasRole('SURVEYOR')")
    public ResponseEntity<List<?>> getAssignedClaims() {
        return ResponseEntity.ok(assessmentService.getAllClaimsForSurveyor());
    }

    @PostMapping("/assessments")
    @PreAuthorize("hasRole('SURVEYOR')")
    public ResponseEntity<Assessment> submitAssessment(@RequestBody AssessmentRequestDTO request) {
        Long surveyorId = SecurityUtil.getCurrentUserId();

        Assessment assessment = assessmentService.submitAssessment(
                request.getClaimId(),
                surveyorId,
                request.getDamageDescription(),
                request.getEstimatedAmount()
        );

        return ResponseEntity.ok(assessment);
    }

    @GetMapping("/history")
    public ResponseEntity<?> getHistory(Authentication authentication) {

        Long userId = (Long) authentication.getPrincipal();

        return ResponseEntity.ok(
                assessmentService.getSurveyorHistory(userId)
        );
    }
}
