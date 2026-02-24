package com.SupplyChainManagement.SupplyChainManagement.user.controller;


import com.SupplyChainManagement.SupplyChainManagement.apiResponse.ApiResponse;
import com.SupplyChainManagement.SupplyChainManagement.user.Repository.UserRepo;
import com.SupplyChainManagement.SupplyChainManagement.user.dto.AssignInspectionManagerRequest;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import com.SupplyChainManagement.SupplyChainManagement.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/me")
    public String me() {
        return "You are authenticated ✅";
    }

    private final UserService userService;
    private final UserRepo userRepo;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/assign")
    public ResponseEntity<ApiResponse> assignInspectionManager(
            @RequestBody AssignInspectionManagerRequest request) {
        User user =userRepo.findById(request.getInspectionManagerId()).get();
        if (user.getManagerId()!=null){
            return new ResponseEntity<>(
                    new ApiResponse<>("Inspection manager already assigned ",user,200),HttpStatus.OK);
        }
        System.out.println("assigning...");
        userService.assignInspectionManager(
                request.getInspectionManagerId(),
                request.getManagerId()
        );
        return new ResponseEntity<>(new ApiResponse<>
                ("Inspection manager assigned successfully",request,200),HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/unassign/{inspectionManagerId}")
    public ResponseEntity<?> unassignInspectionManager(
            @PathVariable UUID inspectionManagerId) {
        System.out.println("controller unassigning");
        userService.unassignInspectionManager(inspectionManagerId);

        return new ResponseEntity<>(new ApiResponse<>(
                "Inspection manager unassigned successfully",null,200),HttpStatus.OK);
    }
}
