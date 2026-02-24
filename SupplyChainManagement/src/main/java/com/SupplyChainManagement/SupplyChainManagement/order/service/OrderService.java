package com.SupplyChainManagement.SupplyChainManagement.order.service;

import com.SupplyChainManagement.SupplyChainManagement.order.dto.CreateOrderRequest;
import com.SupplyChainManagement.SupplyChainManagement.order.entity.Order;
import com.SupplyChainManagement.SupplyChainManagement.order.entity.OrderStatus;
import com.SupplyChainManagement.SupplyChainManagement.order.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request, UUID userId) {

        Order order = Order.builder()
                .productName(request.getProductName())
                .quantity(request.getQuantity())
                .supplierName(request.getSupplierName())
                .createdBy(userId)
                .status(OrderStatus.CREATED)
                .build();

        return orderRepository.save(order);
    }

    public void assignChecklist(UUID orderId, UUID checklistId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setChecklistId(checklistId);
        order.setStatus(OrderStatus.CHECKLIST_ASSIGNED);

        orderRepository.save(order);
    }

    public void assignInspector(UUID orderId, UUID inspectionManagerId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setInspectionManagerId(inspectionManagerId);
        order.setStatus(OrderStatus.INSPECTION_ASSIGNED);

        orderRepository.save(order);
    }

    public List<Order> getOrdersForInspector(UUID inspectorId) {
        return orderRepository.findByInspectionManagerId(inspectorId);
    }

    public void updateStatus(UUID orderId, OrderStatus status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        orderRepository.save(order);
    }
}
