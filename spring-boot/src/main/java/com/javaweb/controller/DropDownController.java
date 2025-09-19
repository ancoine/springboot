package com.javaweb.controller;

import com.javaweb.dto.DropDownItemDto;
import com.javaweb.dto.DropDownItemReponse;
import com.javaweb.service.DropDownDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api")
public class DropDownController {
    private final DropDownDataService dropDownDataService;

    public DropDownController(DropDownDataService dropDownDataService) {
        this.dropDownDataService = dropDownDataService;
    }

    // API gộp - lấy tất cả dropdown data
    @GetMapping("/dropdown-data")
    public ResponseEntity<DropDownItemReponse> getAllDropdownData() {
        DropDownItemReponse response = dropDownDataService.getAllDropdownData();
        return ResponseEntity.ok(response);
    }

    // Các API riêng lẻ
    @GetMapping("/assets")
    public ResponseEntity<List<DropDownItemDto>> getAssets() {
        List<DropDownItemDto> assets = dropDownDataService.getAssets();
        return ResponseEntity.ok(assets);
    }

    @GetMapping("/decrease-reasons")
    public ResponseEntity<List<DropDownItemDto>> getDecreaseReasons() {
        List<DropDownItemDto> reasons = dropDownDataService.getDecreaseReasons();
        return ResponseEntity.ok(reasons);
    }

    @GetMapping("/processing-costs")
    public ResponseEntity<List<DropDownItemDto>> getProcessingCosts() {
        List<DropDownItemDto> costs = dropDownDataService.getProcessingCosts();
        return ResponseEntity.ok(costs);
    }

    @GetMapping("/processing-methods")
    public ResponseEntity<List<DropDownItemDto>> getProcessingMethods() {
        List<DropDownItemDto> methods = dropDownDataService.getProcessingMethods();
        return ResponseEntity.ok(methods);
    }
}
