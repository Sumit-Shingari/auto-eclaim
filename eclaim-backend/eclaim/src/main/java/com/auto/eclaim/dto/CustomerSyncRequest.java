package com.auto.eclaim.dto;

import lombok.Data;

@Data
public class CustomerSyncRequest {
    private String policyNumber;
    private String email;
}
