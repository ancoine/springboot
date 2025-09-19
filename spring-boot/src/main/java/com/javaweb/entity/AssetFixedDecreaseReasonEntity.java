package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@Table(name = "asset_fixed_decrease_reason")
public class AssetFixedDecreaseReasonEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_fixed_decrease_reason_id", nullable = false)
    private Integer assetFixedDecreaseReasonId;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @Column(name = "isUse", nullable = false)
    private Boolean isUse;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;



    @Column(name = "description", length = 255)
    private String description;
}
