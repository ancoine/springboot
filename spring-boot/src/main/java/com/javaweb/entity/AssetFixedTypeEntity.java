package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "asset_fixed_type")
public class AssetFixedTypeEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_fixed_type_id")
    private Integer assetFixedTypeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_fixed_type_parent_id")
    private AssetFixedTypeEntity parent;

    @Column(name = "code", length = 50, nullable = false)
    private String code;

    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @Column(name = "last_year_use_time")
    private Integer lastYearUseTime;

    @Column(name = "new_year_use_time")
    private Integer newYearUseTime;

    @Column(name = "old_depreciation_rate", precision = 18, scale = 4, nullable = false)
    private BigDecimal oldDepreciationRate;

    @Column(name = "new_depreciation_rate", precision = 18, scale = 4, nullable = false)
    private BigDecimal newDepreciationRate;

    @Column(name = "year_application", nullable = false)
    private Integer yearApplication;

    @Column(name = "is_use", nullable = false)
    private Boolean isUse;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @OneToMany(mappedBy = "assetFixedType")
    private List<AssetFixedEntity> assetFixeds;

    @Column(name = "description", length = 255)
    private String description;
}
