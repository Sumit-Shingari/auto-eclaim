package com.auto.eclaim.controller;


import com.auto.eclaim.dto.DecisionRequestDTO;
import com.auto.eclaim.entity.Decision;
import com.auto.eclaim.service.DecisionService;
import com.auto.eclaim.utils.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/adjustor")
public class AdjustorController {

    @Autowired
    private DecisionService decisionService;


    @GetMapping("/claims")
    @PreAuthorize("hasRole('ADJUSTOR')")
    public ResponseEntity<List<?>> getClaims() {
        return ResponseEntity.ok(decisionService.getAllClaimsForAdjustor());
    }

    @PostMapping("/decisions")
    @PreAuthorize("hasRole('ADJUSTOR')")
    public ResponseEntity<Decision> makeDecision(@RequestBody DecisionRequestDTO request) {
        Long adjustorId = SecurityUtil.getCurrentUserId();

        Decision decision = decisionService.decide(
                request.getClaimId(),
                adjustorId,
                request.getApprovedAmount(),
                request.getDecision()
        );

        return ResponseEntity.ok(decision);
    }

    @GetMapping("/history")
    public ResponseEntity<?> getHistory(Authentication authentication) {

        Long userId = (Long) authentication.getPrincipal();

        return ResponseEntity.ok(
                decisionService.getAdjustorHistory(userId)
        );
    }
}
