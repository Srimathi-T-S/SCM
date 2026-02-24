package com.SupplyChainManagement.SupplyChainManagement.checklist.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateChecklistItemRequest {
    @NotBlank
    private String itemName;

    private String description;

    private boolean mandatory;

    private UUID checklistId;
}
