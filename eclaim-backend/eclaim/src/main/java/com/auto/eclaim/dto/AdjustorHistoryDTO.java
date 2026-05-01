package com.auto.eclaim.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class AdjustorHistoryDTO {

    private Long claimId;
    private BigDecimal approvedAmount;
    private String decision;
    private String claimStatus;
}
