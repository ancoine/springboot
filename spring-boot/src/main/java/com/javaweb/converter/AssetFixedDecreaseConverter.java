package com.javaweb.converter;

import com.javaweb.dto.AssetFixedDecreaseRequestDto;
import com.javaweb.entity.AssetFixedDecreaseEntity;
import com.javaweb.entity.AssetFixedEntity;
import com.javaweb.entity.EmployeeEntity;
import com.javaweb.entity.AssetFixedDecreaseReasonEntity;
import com.javaweb.repository.AssetFixedRepository;
import com.javaweb.repository.EmployeeRepository;
import com.javaweb.repository.AssetFixedDecreaseReasonRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AssetFixedDecreaseConverter {

    private final AssetFixedRepository assetFixedRepository;
    private final EmployeeRepository employeeRepository;
    private final AssetFixedDecreaseReasonRepository assetFixedDecreaseReasonRepository;
    private final ModelMapper modelMapper;
    public AssetFixedDecreaseConverter(AssetFixedRepository assetFixedRepository,
                                       EmployeeRepository employeeRepository,
                                       AssetFixedDecreaseReasonRepository assetFixedDecreaseReasonRepository,
                                       ModelMapper modelMapper) {
        this.assetFixedRepository = assetFixedRepository;
        this.employeeRepository = employeeRepository;
        this.assetFixedDecreaseReasonRepository = assetFixedDecreaseReasonRepository;
        this.modelMapper = modelMapper;
    }

    public AssetFixedDecreaseEntity convertToEntity(AssetFixedDecreaseRequestDto dto) {
        AssetFixedDecreaseEntity entity;
        try {
            entity = modelMapper.map(dto, AssetFixedDecreaseEntity.class);

            if (entity.getCreatedDate() == null) {
                entity.setCreatedDate(LocalDateTime.now());
            }
            entity.setModifiedDate(LocalDateTime.now());

            entity.setCode(dto.getVoucherNo());
            entity.setIsActive(true);

            // map tài sản cố định
            if (dto.getAssetFixedId() != null) {
                AssetFixedEntity assetFixed = getAssetFixed(dto.getAssetFixedId());
                entity.setAssetFixed(assetFixed);
                if (assetFixed != null) {
                    entity.setName(assetFixed.getName());
                }
            }

            // map nhân viên lập phiếu
            if (dto.getReporter() != null) {
                entity.setVoucherUser(getEmployee(dto.getReporter()));
            }

            // map lý do giảm
            if (dto.getReasonId() != null) {
                entity.setReason(getReason(dto.getReasonId()));
            }

        } catch (Exception e) {

            throw new RuntimeException("Không thể chuyển đổi dữ liệu phiếu giảm tài sản");
        }

        return entity;

    }
    public AssetFixedEntity getAssetFixed(Integer id) {
        return assetFixedRepository.findById(id).orElse(null);
    }

    public EmployeeEntity getEmployee(Integer id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public AssetFixedDecreaseReasonEntity getReason(Integer id) {
        return assetFixedDecreaseReasonRepository.findById(id).orElse(null);
    }
}
