package com.SupplyChainManagement.SupplyChainManagement.checklist.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "checklist_items")
public class ChecklistItem {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String itemName;

    private String description;

    private boolean mandatory;

    // FK → checklist
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checklist_id", nullable = false)
    @JsonBackReference
    private Checklist checklist;
}