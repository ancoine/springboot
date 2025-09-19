package com.javaweb.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class AssetFixedDecreaseDto {
    private LocalDateTime voucherDate;
    private String code;
    private String name;
    public AssetFixedDecreaseDto(LocalDateTime voucherDate, String code, String name) {
        this.voucherDate = voucherDate;
        this.code = code;

        this.name = name;
    }
}
