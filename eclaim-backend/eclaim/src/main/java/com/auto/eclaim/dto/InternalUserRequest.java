package com.auto.eclaim.dto;

import lombok.Data;

@Data
public class InternalUserRequest {
    private String email;
    private String role; // SURVEYOR / ADJUSTOR
}
