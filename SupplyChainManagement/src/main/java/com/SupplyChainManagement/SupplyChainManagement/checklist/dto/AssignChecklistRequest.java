package com.SupplyChainManagement.SupplyChainManagement.checklist.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AssignChecklistRequest {

    @NotNull
    private UUID checklistId;

    @NotNull
    private UUID inspectorId;

    public static class ChecklistItemRequest {
    }
}