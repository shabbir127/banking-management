package com.banking.dto;

import lombok.Data;

@Data
public class LoginResponseDTO {

    private String token;
    private String tokenType;

    public LoginResponseDTO(String token) {
        this.token = token;
        this.tokenType = "Bearer";
    }
}