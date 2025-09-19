package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="asset")
public class AssetEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="asset_id",nullable = false)
    private Integer assetId;

    @Column(name="code",nullable = false,length = 50)
    private String code;

    @Column(name="name",nullable = false,length = 255)
    private String name;

    @Column(name="asset_purchase_id" ,nullable = false)
    private Integer assetPurchaseId;

    @Column(name="barcode",length = 50)
    private String barCode;

    @Column(name="type",nullable = false)
    private Integer type;

    @Column(name = "status",nullable = false)
    private Integer status;

    @Column(name="is_use",nullable = false)
    private Boolean isUse;

    @Column(name="is_active",nullable = false)
    private Boolean isActive;

    @Column(name="description",length = 255)
    private String description;

    @OneToMany(mappedBy = "asset")
    private List<AssetFixedEntity> assetFixeds;
}
