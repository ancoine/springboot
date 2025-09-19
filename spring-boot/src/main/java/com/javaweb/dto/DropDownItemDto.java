package com.javaweb.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DropDownItemDto {
    private Integer id;
    private String name;

    public DropDownItemDto() {}

    public DropDownItemDto(Integer id, String name) {
        this.id = id;
        this.name = name;
    }
}
