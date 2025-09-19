package com.javaweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "unit")
@Data
@Getter
@Setter
public class UnitEntity extends BaseEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "unit_id")
        private Integer unitId;

        @Column(name = "organization_id", nullable = false)
        private Integer organizationId;

        @Column(name = "type", length = 50, nullable = false)
        private String type;

        @Column(name = "code", length = 50, nullable = false)
        private String code;

        @Column(name = "name", length = 255, nullable = false)
        private String name;

        @Column(name = "level", length = 50, nullable = false)
        private String level;

        @Column(name = "address", length = 255)
        private String address;

        @Column(name = "province", length = 50)
        private String province;

        @Column(name = "commune", length = 50)
        private String commune;

        @Column(name = "unit_budget_parent_id")
        private Integer unitBudgetParentId;

        @Column(name = "unit_parent_id")
        private Integer unitParentId;

        @Column(name = "local_code", length = 50)
        private String localCode;

        @Column(name = "tax_code", length = 50)
        private String taxCode;

        @Column(name = "phone_number", length = 50)
        private String phoneNumber;

        @Column(name = "fax", length = 50)
        private String fax;

        @Column(name = "bank_account", length = 50)
        private String bankAccount;

        @Column(name = "email", length = 255)
        private String email;

        @Column(name = "website", length = 255)
        private String website;

        @Column(name = "treasury_account", length = 50)
        private String treasuryAccount;

        @Column(name = "treasury_code", length = 50)
        private String treasuryCode;

        @Column(name = "treasury_name", length = 255)
        private String treasuryName;

        @Column(name = "treasury_address", length = 50)
        private String treasuryAddress;

        @Column(name = "withholding_rate")
        private Integer withholdingRate;

        @Column(name = "is_active", nullable = false)
        private Boolean isActive;


        @Column(name = "description", length = 255)
        private String description;

}
