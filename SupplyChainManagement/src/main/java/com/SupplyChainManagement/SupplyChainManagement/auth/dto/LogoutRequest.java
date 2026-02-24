package com.SupplyChainManagement.SupplyChainManagement.auth.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LogoutRequest {
    @NotBlank
    private String refreshToken;
}
