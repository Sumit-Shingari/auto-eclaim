package com.auto.eclaim.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ClaimDetailsResponse {

    private Long id;
    private String claimNumber;
    private String description;
    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private AssessmentDTO assessment;
    private DecisionDTO decision;

    @Data
    @Builder
    public static class AssessmentDTO {
        private String damageDescription;
        private BigDecimal estimatedAmount;
    }

    @Data
    @Builder
    public static class DecisionDTO {
        private BigDecimal approvedAmount;
        private String decision;
    }
}
