package com.SupplyChainManagement.SupplyChainManagement.auth.dto;


import com.SupplyChainManagement.SupplyChainManagement.user.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank
    private String name;

    @Email @NotBlank
    private String email;
    private String phoneNo;

    @Size(min = 6) @NotBlank
    private String password;

    @NotNull // @NotBlank works only for String.
    private Role role;
}
