package com.SupplyChainManagement.SupplyChainManagement.checklist.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateChecklistRequest {

    @NotBlank
    private String title;

    private String description;
}