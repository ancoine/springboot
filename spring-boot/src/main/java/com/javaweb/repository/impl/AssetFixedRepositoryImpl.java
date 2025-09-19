package com.javaweb.repository.impl;

import com.javaweb.entity.AssetFixedEntity;
import com.javaweb.repository.AssetFixedRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Repository
public class AssetFixedRepositoryImpl implements AssetFixedCustomerIRepository {


    @Override
    public List<AssetFixedEntity> findAll() {

        return List.of();
    }
}
