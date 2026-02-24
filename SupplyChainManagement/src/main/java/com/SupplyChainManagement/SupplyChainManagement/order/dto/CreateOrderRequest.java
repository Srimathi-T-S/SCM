package com.SupplyChainManagement.SupplyChainManagement.order.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {
    private String productName;
    private int quantity;
    private String supplierName;
}