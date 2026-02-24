package com.SupplyChainManagement.SupplyChainManagement.user.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AssignInspectionManagerRequest {

    private UUID inspectionManagerId;
    private UUID managerId;
}
