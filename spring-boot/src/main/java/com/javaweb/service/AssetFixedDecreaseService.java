package com.javaweb.service;

import com.javaweb.converter.AssetFixedDecreaseConverter;
import com.javaweb.dto.AssetFixedDecreaseDto;
import com.javaweb.dto.AssetFixedDto;
import com.javaweb.dto.AssetFixedDecreaseRequestDto;
import com.javaweb.entity.AssetFixedDecreaseEntity;
import com.javaweb.entity.AssetFixedEntity;
import com.javaweb.entity.VoucherEntity;
import com.javaweb.repository.AssetFixedDecreaseRepository;
import com.javaweb.repository.AssetFixedRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssetFixedDecreaseService {
    private final AssetFixedRepository assetFixedRepository;
    private final AssetFixedDecreaseConverter assetFixedDecreaseConverter;
    private final AssetFixedDecreaseRepository assetFixedDecreaseRepository;
    public AssetFixedDecreaseService(AssetFixedRepository assetFixedRepository,
                                     AssetFixedDecreaseRepository assetFixedDecreaseRepository,
                                     AssetFixedDecreaseConverter assetFixedDecreaseConverter) {
        this.assetFixedRepository = assetFixedRepository;
        this.assetFixedDecreaseConverter = assetFixedDecreaseConverter;
        this.assetFixedDecreaseRepository = assetFixedDecreaseRepository;
    }


    public List<AssetFixedDto> getAllDecrease() {
        // Lấy các dữ liệu từ các repository
        List<AssetFixedEntity> assetFixedEntities = assetFixedRepository.findAllActiveAssetFixed();
        List<AssetFixedDecreaseEntity> assetFixedDecreases = assetFixedRepository.findAllActiveAssetFixedDecreases();
        List<VoucherEntity> vouchers = assetFixedRepository.findAllActiveVouchers();

        // Danh sách chứa kết quả kết hợp
        List<AssetFixedDto> assetFixedDtos = new ArrayList<>();

        // Kết hợp dữ liệu từ ba danh sách
        for (AssetFixedEntity af : assetFixedEntities) {
            for (AssetFixedDecreaseEntity afd : assetFixedDecreases) {
                for (VoucherEntity v : vouchers) {
                    // Logic kết hợp dữ liệu, có thể lọc thêm điều kiện nếu cần
//                    if (afd.getVoucherNo().equals(v.getVoucherCode())) {  // Giả sử voucherNo của afd và voucherCode của v phải khớp
                        AssetFixedDto dto = new AssetFixedDto(
                                af.getCode(),
                                af.getName(),
                                afd.getVoucherDate(),
                                v.getVoucherCode(),
                                af.getAssetFixedId()
                        );
                        assetFixedDtos.add(dto);
                    }
                }
//            }
        }

        // Trả về danh sách kết quả
        return assetFixedDtos;
    }


//    public List<AssetFixedDto> getAllAssetFixedDto() {
//        return assetFixedRepository.findAll().stream().map(entity -> new AssetFixedDto(
//                  entity.getCode(),
//                entity.getName()
//        )).collect(Collectors.toList());
//    }



    //xoas
    public void deleteById(Integer id) {
        if (!assetFixedRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy phiếu giảm với id = " + id);
        }
        assetFixedDecreaseRepository.deleteById(id);
        assetFixedRepository.deleteById(id);

    }

    // them +sua
    public AssetFixedDecreaseEntity saveOrUpdate(Integer id, AssetFixedDecreaseRequestDto dto) {
        AssetFixedDecreaseEntity entity;

        if (id == null) {
            // CREATE
            entity = assetFixedDecreaseConverter.convertToEntity(dto);
        } else {
            // UPDATE
            entity = assetFixedDecreaseRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy phiếu giảm với id = " + id));

            if (dto.getAssetFixedId() != null) {
                entity.setAssetFixed(assetFixedDecreaseConverter.getAssetFixed(dto.getAssetFixedId()));
                if (entity.getAssetFixed() != null) {
                    entity.setName(entity.getAssetFixed().getName());
                }
            }

            if (dto.getReporter() != null) {
                entity.setVoucherUser(assetFixedDecreaseConverter.getEmployee(dto.getReporter()));
            }

            if (dto.getReasonId() != null) {
                entity.setReason(assetFixedDecreaseConverter.getReason(dto.getReasonId()));
            }

            entity.setVoucherNo(dto.getVoucherNo());
            entity.setVoucherDate(dto.getVoucherDate());
            entity.setType(dto.getType() != null ? dto.getType() : entity.getType());
            entity.setInvoiceNo(dto.getInvoiceNo());
            entity.setInvoiceDate(dto.getInvoiceDate());
            entity.setDecRev(dto.getDecRev());
            entity.setDepAccPaid(dto.getDepAccPaid());
            entity.setDepAccUnpaid(dto.getDepAccUnpaid());
            entity.setAssetProcCost(dto.getAssetProcCost());
            entity.setDescription(dto.getDescription());
        }

        return assetFixedDecreaseRepository.save(entity);

    }


}
