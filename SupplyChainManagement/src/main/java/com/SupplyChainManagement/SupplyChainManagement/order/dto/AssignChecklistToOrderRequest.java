package com.SupplyChainManagement.SupplyChainManagement.order.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AssignChecklistToOrderRequest {
    private UUID orderId;
    private UUID checklistId;
}
