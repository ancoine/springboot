package com.javaweb.repository;

import com.javaweb.dto.AssetFixedDto;
import com.javaweb.entity.AssetFixedDecreaseEntity;
import com.javaweb.entity.AssetFixedEntity;
import com.javaweb.entity.VoucherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AssetFixedRepository extends JpaRepository<AssetFixedEntity, Integer> {
    @Query("SELECT af FROM AssetFixedEntity af ")
    List<AssetFixedEntity> findAllActiveAssetFixed();

    @Query("SELECT afd FROM AssetFixedDecreaseEntity afd ")
    List<AssetFixedDecreaseEntity> findAllActiveAssetFixedDecreases();

    @Query("SELECT v FROM VoucherEntity v ")
    List<VoucherEntity> findAllActiveVouchers();
}
