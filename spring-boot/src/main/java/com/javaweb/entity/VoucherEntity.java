package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Entity
@Table(name = "voucher")
@Getter
@Setter
public class VoucherEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "voucher_id")
    private Integer voucherId;

    @Column(name = "voucher_code", length = 50, nullable = false)
    private String voucherCode ;

    @Column(name = "voucher_name", length = 255, nullable = false)
    private String voucherName;

    @Column(name = "display_Order")
    private Integer displayOrder;

    @Column(name = "is_auto_numbering", nullable = false)
    private Boolean isAutoNumbering;

}
