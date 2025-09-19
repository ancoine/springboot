package com.javaweb.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "budget_type")
public class BudgetTypeEntity  extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_type_id")
    private Integer budgetTypeId;

    @Column(name = "budget_type_code", length = 50, nullable = false)
    private String budgeTypeCode;

    @Column(name = "budget_type_name", length = 255, nullable = false)
    private String budgeTypeName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "budget_type_parent_id")
    private BudgetTypeEntity parent;

    @Column(name = "is_use", nullable = false)
    private Boolean isUse;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;



    @Column(name = "description", length = 255)
    private String description;
}
