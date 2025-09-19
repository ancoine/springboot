package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@Table(name = "asset_depreciation_calculate")
public class AssetDepreciationCalculateEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_depreciation_calculate_id", nullable = false)
    private Integer assetDepreciationCalculateId;

    @Column(name = "year", nullable = false)
    private Integer year;

    @ManyToOne
    @JoinColumn(name = "reporter", referencedColumnName = "employee_id")
    private EmployeeEntity reporter;

    @Column(name = "description", length = 250)
    private String description;

    @Column(name = "voucher_no", length = 50, unique = true)
    private String voucherNo;

    @Column(name = "voucher_date", nullable = false)
    private LocalDateTime voucherDate;  // Trường ngày chứng từ (Voucher Date)

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;
}
