package com.SupplyChainManagement.SupplyChainManagement.checklist.repo;

import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.ChecklistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChecklistItemRepo extends JpaRepository<ChecklistItem, UUID> {

    List<ChecklistItem> findByChecklistId(UUID checklistId);
}