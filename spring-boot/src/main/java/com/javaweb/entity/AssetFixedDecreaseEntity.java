package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "asset_fixed_decrease")
public class AssetFixedDecreaseEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_fixed_decrease_id", nullable = false)
    private Integer assetFixedDecreaseId;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_fixed_type_id", referencedColumnName = "asset_fixed_type_id")
    private AssetFixedTypeEntity assetFixedType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_fixed_id", referencedColumnName = "asset_fixed_id")
    private AssetFixedEntity assetFixed;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voucher_user", referencedColumnName = "employee_id")
    private EmployeeEntity voucherUser;

    @Column(name = "voucher_no", length = 50)
    private String voucherNo;

    @Column(name = "voucher_date")
    private LocalDateTime voucherDate;

    @Column(name = "type", nullable = false)
    private Integer type;

    @Column(name = "invoice_no", length = 50)
    private String invoiceNo;

    @Column(name = "invoice_date")
    private LocalDateTime invoiceDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_fixed_decrease_reason_id", referencedColumnName = "asset_fixed_decrease_reason_id")
    private AssetFixedDecreaseReasonEntity reason;

    @Column(name = "dec_rev")
    private Integer decRev;

    @Column(name = "dep_acc_unpaid")
    private Integer depAccUnpaid;

    @Column(name = "dep_acc_paid")
    private Integer depAccPaid;

    @Column(name = "asset_proc_cost")
    private Integer assetProcCost;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "description", length = 255)
    private String description;
}
