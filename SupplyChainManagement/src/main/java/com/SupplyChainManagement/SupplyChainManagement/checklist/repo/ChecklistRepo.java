package com.SupplyChainManagement.SupplyChainManagement.checklist.repo;


import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.Checklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
public interface ChecklistRepo extends JpaRepository<Checklist, UUID> {

    List<Checklist> findByAssignedInspectorId(UUID inspectorId);

}