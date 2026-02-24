package com.SupplyChainManagement.SupplyChainManagement.order.controller;

import com.SupplyChainManagement.SupplyChainManagement.order.dto.AssignInspectorToOrderRequest;
import com.SupplyChainManagement.SupplyChainManagement.order.dto.AssignChecklistToOrderRequest;
import com.SupplyChainManagement.SupplyChainManagement.order.dto.CreateOrderRequest;
import com.SupplyChainManagement.SupplyChainManagement.order.entity.Order;
import com.SupplyChainManagement.SupplyChainManagement.order.entity.OrderStatus;
import com.SupplyChainManagement.SupplyChainManagement.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // create order
    @PostMapping
    public ResponseEntity<?> createOrder(
            @RequestBody CreateOrderRequest request,
            Authentication authentication) {

        UUID userId = UUID.fromString(authentication.name());

        Order order = orderService.createOrder(request, userId);

        return ResponseEntity.ok(order);
    }

    // assign checklist
    @PostMapping("/assign-checklist")
    public ResponseEntity<?> assignChecklist(
            @RequestBody AssignChecklistToOrderRequest request) {

        orderService.assignChecklist(
                request.getOrderId(),
                request.getChecklistId()
        );

        return ResponseEntity.ok("Checklist assigned");
    }

    // assign inspector
    @PostMapping("/assign-inspector")
    public ResponseEntity<?> assignInspector(
            @RequestBody AssignInspectorToOrderRequest request) {

        orderService.assignInspector(
                request.getOrderId(),
                request.getInspectionManagerId()
        );

        return ResponseEntity.ok("Inspector assigned");
    }

    // inspector orders
    @GetMapping("/inspector/{id}")
    public ResponseEntity<?> getInspectorOrders(@PathVariable UUID id) {
        return ResponseEntity.ok(orderService.getOrdersForInspector(id));
    }

    // update status
    @PutMapping("/status/{orderId}/{status}")
    public ResponseEntity<?> updateStatus(
            @PathVariable UUID orderId,
            @PathVariable OrderStatus status) {

        orderService.updateStatus(orderId, status);
        return ResponseEntity.ok("Order status updated");
    }
}