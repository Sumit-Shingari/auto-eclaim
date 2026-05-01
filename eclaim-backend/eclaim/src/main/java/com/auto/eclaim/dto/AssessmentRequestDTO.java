package com.auto.eclaim.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AssessmentRequestDTO {
    private Long claimId;
    private String damageDescription;
    private BigDecimal estimatedAmount;
}
