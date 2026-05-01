package com.auto.eclaim.controller;


import com.auto.eclaim.dto.ClaimRequestDTO;
import com.auto.eclaim.entity.Claim;
import com.auto.eclaim.service.ClaimService;
import com.auto.eclaim.utils.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Claim> createClaim(@RequestBody ClaimRequestDTO request) {
        Long userId = SecurityUtil.getCurrentUserId();
        Claim claim = claimService.createClaim(userId, request.getDescription());
        return ResponseEntity.ok(claim);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<Claim>> getMyClaims() {
        Long userId = SecurityUtil.getCurrentUserId();
        return ResponseEntity.ok(claimService.getClaimsByCustomer(userId));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('CUSTOMER','SURVEYOR','ADJUSTOR')")
    public ResponseEntity<?> getClaimById(
            @PathVariable Long id,
            Authentication authentication
    ) {

        Long userId = (Long) authentication.getPrincipal();

        return ResponseEntity.ok(
                claimService.getClaimById(id, userId)
        );
    }
}
