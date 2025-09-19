package com.javaweb.repository;

import com.javaweb.entity.AssetFixedDecreaseEntity;
import com.javaweb.entity.AssetFixedDecreaseReasonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetFixedDecreaseReasonRepository extends JpaRepository<AssetFixedDecreaseReasonEntity, Integer> {
}
