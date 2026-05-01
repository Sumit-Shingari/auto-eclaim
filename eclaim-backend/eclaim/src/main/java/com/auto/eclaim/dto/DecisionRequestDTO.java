package com.auto.eclaim.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DecisionRequestDTO {
    private Long claimId;
    private BigDecimal approvedAmount;
    private String decision; // APPROVED / REJECTED
}
