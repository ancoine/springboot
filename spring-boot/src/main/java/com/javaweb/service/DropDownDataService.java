package com.javaweb.service;

import com.javaweb.dto.DropDownItemDto;
import com.javaweb.dto.DropDownItemReponse;
import com.javaweb.entity.AssetFixedDecreaseEntity;
import com.javaweb.entity.AssetFixedEntity;
import com.javaweb.repository.AssetFixedDecreaseRepository;
import com.javaweb.repository.AssetFixedRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DropDownDataService { // Sửa tên class
    private final AssetFixedRepository assetFixedRepository;
    private final AssetFixedDecreaseRepository assetFixedDecreaseRepository;

    public DropDownDataService(AssetFixedRepository assetFixedRepository, // Sửa constructor name
                               AssetFixedDecreaseRepository assetFixedDecreaseRepository) {
        this.assetFixedRepository = assetFixedRepository;
        this.assetFixedDecreaseRepository = assetFixedDecreaseRepository;
    }

    // Lấy tất cả dropdown data trong 1 lần
    public DropDownItemReponse getAllDropdownData() {
        DropDownItemReponse response = new DropDownItemReponse();

        // Lấy danh sách tài sản từ bảng AssetFixed
        response.setAssets(getAssets());

        // Lấy danh sách lý do giảm từ bảng AssetFixedDecrease
        response.setDecreaseReasons(getDecreaseReasons());

        // Lấy danh sách chi phí xử lý từ bảng AssetFixedDecrease
        response.setProcessingCosts(getProcessingCosts());

        // Tạm thời để trống hoặc lấy từ bảng khác
        response.setProcessingMethods(getProcessingMethods());

        return response;
    }

    // Lấy danh sách tài sản từ bảng AssetFixed
    public List<DropDownItemDto> getAssets() {
        List<AssetFixedEntity> assets = assetFixedRepository.findAllActiveAssetFixed();
        return assets.stream()
                .map(asset -> new DropDownItemDto(asset.getAssetFixedId(), asset.getName()))
                .collect(Collectors.toList());
    }

    // Lấy danh sách lý do giảm từ bảng AssetFixedDecrease
    public List<DropDownItemDto> getDecreaseReasons() {
        List<AssetFixedDecreaseEntity> decreases = assetFixedDecreaseRepository.findAll();
        return decreases.stream()
                .filter(decrease -> decrease.getReason() != null) // Lọc những record có reason
                .map(decrease -> new DropDownItemDto(
                        decrease.getReason().getAssetFixedDecreaseReasonId(),
                        decrease.getReason().getName()
                ))
                .distinct() // Loại bỏ duplicate
                .collect(Collectors.toList());
    }

    // Lấy danh sách chi phí xử lý từ bảng AssetFixedDecrease
    public List<DropDownItemDto> getProcessingCosts() {
        List<AssetFixedDecreaseEntity> decreases = assetFixedDecreaseRepository.findAll();
        return decreases.stream()
                .filter(decrease -> decrease.getAssetProcCost() != null) // Lọc những record có chi phí xử lý
                .map(decrease -> new DropDownItemDto(
                        decrease.getAssetFixedDecreaseId(),
                        decrease.getAssetProcCost().toString() // Hoặc có thể có field riêng cho tên chi phí
                ))
                .distinct() // Loại bỏ duplicate
                .collect(Collectors.toList());
    }

    // Lấy danh sách hình thức xử lý (có thể từ bảng khác hoặc hardcode)
    public List<DropDownItemDto> getProcessingMethods() {
        // Tạm thời hardcode, hoặc lấy từ bảng khác
        return List.of(
                new DropDownItemDto(1, "Thanh lý"),
                new DropDownItemDto(2, "Chuyển giao"),
                new DropDownItemDto(3, "Loại bỏ")
        );
    }
}