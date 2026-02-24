package com.SupplyChainManagement.SupplyChainManagement.checklist.service;

import com.SupplyChainManagement.SupplyChainManagement.checklist.dto.CreateChecklistItemRequest;
import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.Checklist;
import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.ChecklistItem;
import com.SupplyChainManagement.SupplyChainManagement.checklist.repo.ChecklistItemRepo;
import com.SupplyChainManagement.SupplyChainManagement.checklist.repo.ChecklistRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChecklistItemService {

    private final ChecklistItemRepo checklistItemRepository;
    private final ChecklistRepo checklistRepository;

    public ChecklistItem createItem(CreateChecklistItemRequest req) {
        System.out.println("create item service");
        Checklist checklist = checklistRepository.findById(req.getChecklistId())
                .orElseThrow(() -> new RuntimeException("Checklist not found"));

        ChecklistItem item = ChecklistItem.builder()
                .itemName(req.getItemName())
                .description(req.getDescription())
                .mandatory(req.isMandatory())
                .checklist(checklist)
                .build();

        return checklistItemRepository.save(item);
    }

    public List<ChecklistItem> getItems(UUID checklistId) {
        System.out.println("getItems service...");
        return checklistItemRepository.findByChecklistId(checklistId);
    }
}