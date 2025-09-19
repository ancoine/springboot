package com.javaweb.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class AssetFixedDto {
    private String code;
    private String name;
    private LocalDateTime voucherDate;
    private String voucherCode;
    private Integer asserFixedId;
    public AssetFixedDto(String code, String name, LocalDateTime voucherDate, String voucherCode, Integer asserFixedId) {
        this.code = code;
        this.voucherDate = voucherDate;
        this.name = name;
        this.voucherCode = voucherCode;
this.asserFixedId = asserFixedId;
    }
}
