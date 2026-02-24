package com.SupplyChainManagement.SupplyChainManagement.user.service;

import com.SupplyChainManagement.SupplyChainManagement.user.Repository.UserRepo;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.Role;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;//Lombok creates constructor only for final fields,without final userRepo will be null

    public void assignInspectionManager(UUID inspectionManagerId,UUID managerId){
        System.out.println("assignInspectionManager service...");
        User inspector = userRepo.findById(inspectionManagerId).orElseThrow(
                ()-> new RuntimeException("Inspection manager not found"));

        User manager = userRepo.findById(managerId).orElseThrow(
                ()-> new RuntimeException("Inspection manager not found"));

        // 1️⃣ Target must be INSPECTION_MANAGER
        if (inspector.getRole() != Role.INSPECTION_MANAGER) {
            throw new RuntimeException("Target user must be INSPECTION_MANAGER");
        }

        // 2️⃣ Manager must be ADMIN or PROCUREMENT_MANAGER
        if (!(manager.getRole() == Role.ADMIN ||
                manager.getRole() == Role.PROCUREMENT_MANAGER)) {
            throw new RuntimeException("Manager must be ADMIN or PROCUREMENT_MANAGER");
        }

        inspector.setManagerId(managerId);
        userRepo.save(inspector);
    }

    public void unassignInspectionManager(UUID inspectionManagerId) {
        System.out.println("controller unassigning");
        User inspector = userRepo.findById(inspectionManagerId)
                .orElseThrow(() -> new RuntimeException("Inspection manager not found"));

        if (inspector.getRole() != Role.INSPECTION_MANAGER) {
            throw new RuntimeException("Target user must be INSPECTION_MANAGER");
        }

        inspector.setManagerId(null);
        userRepo.save(inspector);
    }
}
