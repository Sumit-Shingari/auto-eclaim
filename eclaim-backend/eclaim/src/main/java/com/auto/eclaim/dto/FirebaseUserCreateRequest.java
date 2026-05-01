package com.auto.eclaim.dto;

import lombok.Data;

@Data
public class FirebaseUserCreateRequest {
    private String email;
    private String password;
    private String role; // CUSTOMER / SURVEYOR / ADJUSTOR
}
