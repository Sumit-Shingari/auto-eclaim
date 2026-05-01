package com.auto.eclaim.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class SurveyorHistoryDTO {

    private Long claimId;
    private String damageDescription;
    private BigDecimal estimatedAmount;
    private String claimStatus;
}
