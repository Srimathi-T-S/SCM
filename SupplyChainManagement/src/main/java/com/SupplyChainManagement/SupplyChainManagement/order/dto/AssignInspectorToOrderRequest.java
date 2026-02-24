package com.SupplyChainManagement.SupplyChainManagement.order.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AssignInspectorToOrderRequest {
    private UUID orderId;
    private UUID inspectionManagerId;
}
