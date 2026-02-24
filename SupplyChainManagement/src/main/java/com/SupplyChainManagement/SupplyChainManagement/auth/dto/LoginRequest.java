package com.SupplyChainManagement.SupplyChainManagement.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
     @NotBlank
    private String emailOrPhoneNo;//email or phoneNo

    @NotBlank
    private String password;
}
