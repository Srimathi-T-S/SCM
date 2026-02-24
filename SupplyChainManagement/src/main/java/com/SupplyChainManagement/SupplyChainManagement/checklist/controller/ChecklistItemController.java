package com.SupplyChainManagement.SupplyChainManagement.checklist.controller;

import com.SupplyChainManagement.SupplyChainManagement.apiResponse.ApiResponse;
import com.SupplyChainManagement.SupplyChainManagement.checklist.dto.CreateChecklistItemRequest;
import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.ChecklistItem;
import com.SupplyChainManagement.SupplyChainManagement.checklist.service.ChecklistItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/checklist-items")
@RequiredArgsConstructor
public class ChecklistItemController {

    private final ChecklistItemService checklistItemService;

    @PreAuthorize("hasRole('INSPECTION_MANAGER')")
    @PostMapping
    public ResponseEntity<ApiResponse<ChecklistItem>> createItem(@RequestBody CreateChecklistItemRequest req) {
        System.out.println("create item controller");
        ChecklistItem item= checklistItemService.createItem(req);
        return new ResponseEntity<>(new ApiResponse<>("ChecklistItem created",item,201),
                HttpStatus.CREATED);
    }

    @GetMapping("/{checklistId}")
    public ResponseEntity<ApiResponse<List<ChecklistItem>>> getItems(@PathVariable UUID checklistId) {
        System.out.println("getItems controller...");
        List<ChecklistItem> items= checklistItemService.getItems(checklistId);

        return new ResponseEntity<>(new ApiResponse<>("ChecklistItem retrieved",items,200),
                HttpStatus.OK);
    }
}