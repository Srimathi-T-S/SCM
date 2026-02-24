package com.SupplyChainManagement.SupplyChainManagement.checklist.service;

import com.SupplyChainManagement.SupplyChainManagement.checklist.dto.AssignChecklistRequest;
import com.SupplyChainManagement.SupplyChainManagement.checklist.dto.CreateChecklistRequest;
import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.Checklist;
import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.ChecklistStatus;
import com.SupplyChainManagement.SupplyChainManagement.checklist.repo.ChecklistRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChecklistService {

    private final ChecklistRepo checklistRepository;

    public Checklist createChecklist(CreateChecklistRequest request, UUID createdBy) {
        System.out.println("creating checklist service...");
        Checklist checklist = Checklist.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(ChecklistStatus.CREATED)
                .createdBy(createdBy)
                .build();

        return checklistRepository.save(checklist);
    }

    public void assignChecklist(AssignChecklistRequest request) {

        Checklist checklist = checklistRepository.findById(request.getChecklistId())
                .orElseThrow(() -> new RuntimeException("Checklist not found"));

        checklist.setAssignedInspectorId(request.getInspectorId());
        checklist.setStatus(ChecklistStatus.ASSIGNED);

        checklistRepository.save(checklist);
    }

    public List<Checklist> getMyChecklists(UUID inspectorId) {
        return checklistRepository.findByAssignedInspectorId(inspectorId);
    }
}