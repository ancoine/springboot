package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
@Table(name = "voucher_number_config")
public class VoucherNumberConfigEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "voucher_number_id")
    private Integer voucherNumberId;

    @Column(name = "unit_id", nullable = false)
    private Integer unitId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voucher_id", nullable = false)
    private VoucherEntity voucher;   // FK -> voucher

    @Column(name = "module", length = 50, nullable = false)
    private String module;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "prefix", length = 50, nullable = false)
    private String prefix;

    @Column(name = "length_value", nullable = false)
    private Integer lengthValue;

    @Column(name = "value", nullable = false)
    private Integer value;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;


}
