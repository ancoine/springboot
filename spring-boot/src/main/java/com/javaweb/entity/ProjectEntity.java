package com.javaweb.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "project")
public class ProjectEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Integer projectId;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "name", length = 900, nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private ProjectEntity parent;

    @Column(name = "period")
    private String period;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "project_group")
    private Integer projectGroup;

    @Column(name = "project_type")
    private Integer projectType;

    @Column(name = "investment_grade")
    private Integer investmentGrade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "budgetkinditem_id")
    private BudgetTypeEntity budgetType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "targetprogram_id")
    private TargetProgramEntity targetProgram;

    @Column(name = "inor", length = 255)
    private String inor;

    @Column(name = "startdate")
    private LocalDateTime startDate;

    @Column(name = "finishdate")
    private LocalDateTime finishDate;

    @Column(name = "construction_location", length = 255)
    private String constructionLocation;

    @Column(name = "designcapacity", length = 255)
    private String designCapacity;

    @Column(name = "district_type")
    private Integer districtType;

    @Column(name = "is_criteria", nullable = false)
    private Boolean isCriteria;


}
