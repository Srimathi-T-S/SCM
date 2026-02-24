package com.SupplyChainManagement.SupplyChainManagement.order.repo;


import com.SupplyChainManagement.SupplyChainManagement.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    List<Order> findByInspectionManagerId(UUID inspectionManagerId);
}