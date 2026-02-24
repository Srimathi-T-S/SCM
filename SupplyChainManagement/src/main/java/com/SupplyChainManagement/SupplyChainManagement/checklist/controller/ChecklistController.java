package com.SupplyChainManagement.SupplyChainManagement.checklist.controller;

import com.SupplyChainManagement.SupplyChainManagement.apiResponse.ApiResponse;
import com.SupplyChainManagement.SupplyChainManagement.checklist.dto.AssignChecklistRequest;
import com.SupplyChainManagement.SupplyChainManagement.checklist.dto.CreateChecklistRequest;
import com.SupplyChainManagement.SupplyChainManagement.checklist.entity.Checklist;
import com.SupplyChainManagement.SupplyChainManagement.checklist.service.ChecklistService;
import com.SupplyChainManagement.SupplyChainManagement.user.Repository.UserRepo;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/checklists")
@RequiredArgsConstructor
public class ChecklistController {

    private final ChecklistService checklistService;
    private final UserRepo userRepo;

    // Inspection Manager creates checklist
    @PreAuthorize("hasRole('INSPECTION_MANAGER')")
    @PostMapping
    public ResponseEntity<ApiResponse<Checklist>> createChecklist(
            @Valid @RequestBody CreateChecklistRequest request,
            Authentication authentication) {
        System.out.println("creating checklist controller");

        String email = authentication.getName();

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UUID userId = user.getId();

        Checklist checklist=
                checklistService.createChecklist(request, userId);

        return new ResponseEntity<>(new ApiResponse<>
                ("Checklist created successfully",checklist,201), HttpStatus.CREATED);
    }

    // Admin assigns checklist to inspector
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/assign")
    public ResponseEntity<ApiResponse> assignChecklist(
            @Valid @RequestBody AssignChecklistRequest request) {

//      Checklist c  request.getChecklistId();

        checklistService.assignChecklist(request);
        return new ResponseEntity<>(new ApiResponse<>
                ("Checklist assigned successfully",request,200), HttpStatus.OK);
    }

    // Inspector views assigned checklists
    @PreAuthorize("hasRole('INSPECTION_MANAGER')")
    @GetMapping("/my/{inspectorId}")
    public ResponseEntity<ApiResponse<List<Checklist>>> getMyChecklists(
            @PathVariable UUID inspectorId) {

        List<Checklist> checklists=
                checklistService.getMyChecklists(inspectorId);

        return new ResponseEntity<>(new ApiResponse<>
                ("Checklists retrieved successfully",checklists,200), HttpStatus.OK);
    }
}