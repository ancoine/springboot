package com.javaweb.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class DropDownItemReponse {
    private List<DropDownItemDto> assets;
    private List<DropDownItemDto> processingMethods;
    private List<DropDownItemDto> decreaseReasons;
    private List<DropDownItemDto> processingCosts;

    public DropDownItemReponse() {
    }
}
