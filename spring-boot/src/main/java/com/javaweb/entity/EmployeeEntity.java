package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "employee")
public class EmployeeEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id", nullable = false)
    private Integer employeeId;

    @Column(name = "employee_code", length = 50, nullable = false)
    private String employeeCode;

    @Column(name = "employee_name", length = 255, nullable = false)
    private String employeeName;

    @Column(name = "department", length = 255)
    private String department;

    @Column(name = "position", length = 255)
    private String position;

    @Column(name = "gender", length = 50)
    private String gender;

    @Column(name = "employee_type", nullable = false)
    private Integer employeeType;

    @Column(name = "rank_code", length = 50)
    private String rankCode;

    @Column(name = "phone", length = 50)
    private String phone;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    // Liên kết các tài sản, dựa vào createdBy trong BaseEntity
    @OneToMany(mappedBy = "createdBy")
    private List<AssetEntity> assets;

    @OneToMany(mappedBy = "createdBy")
    private List<AssetFixedEntity> assetFixeds;

    @OneToMany(mappedBy = "createdBy")
    private List<AssetFixedDecreaseEntity> assetFixedDecrease;
}
