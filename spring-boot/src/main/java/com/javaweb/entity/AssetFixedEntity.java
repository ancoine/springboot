package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "asset_fixed")
public class AssetFixedEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_fixed_id", nullable = false)
    private Integer assetFixedId;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_id", referencedColumnName = "asset_id")
    private AssetEntity asset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_fixed_type_id", referencedColumnName = "asset_fixed_type_id")
    private AssetFixedTypeEntity assetFixedType;

    @Column(name = "unit", length = 50)
    private String unit;
    @OneToMany(mappedBy = "assetFixed", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AssetFixedDecreaseEntity> assetFixedDecreases;
    @Column(name = "asset_fixed_card", length = 50)
    private String assetFixedCard;

    @Column(name = "is_Use", nullable = false)
    private Boolean isUse;

    @Column(name = "is_Active", nullable = false)
    private Boolean isActive;

    @Column(name = "description", length = 255)
    private String description;
}
