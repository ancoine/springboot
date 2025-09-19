package com.javaweb.dto;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AssetFixedDecreaseRequestDto {
    private Integer assetFixedId;
    private Integer reporter;
    private String voucherNo;
    private LocalDateTime voucherDate;
    private String decisionNo;
    private LocalDateTime decisionDate;
    private Integer type;
    private String invoiceNo;
    private LocalDateTime invoiceDate;
    private Integer reasonId;
    private Integer decRev;
    private Integer depAccUnpaid;
    private Integer depAccPaid;
    private Integer assetProcCost;
    private String description;

}
