package com.javaweb.controller;

import com.javaweb.dto.AssetFixedDto;
import com.javaweb.dto.AssetFixedDecreaseRequestDto;
import com.javaweb.entity.AssetFixedDecreaseEntity;
import com.javaweb.service.AssetFixedDecreaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/asset-fixed-decreases")
public class AssetFixedDecreaseController {
 private final AssetFixedDecreaseService assetFixedDecreaseService;
  public AssetFixedDecreaseController(AssetFixedDecreaseService assetFixedDecreaseService) {
      this.assetFixedDecreaseService = assetFixedDecreaseService;
  }

  @GetMapping
    public List<AssetFixedDto> getAll(){
      return assetFixedDecreaseService.getAllDecrease();
  }

  //xoa
  @DeleteMapping("/{id}")
  public void delete(@PathVariable Integer id) {
      assetFixedDecreaseService.deleteById(id);
  }
 // them
 @PostMapping
 public AssetFixedDecreaseEntity create(@RequestBody AssetFixedDecreaseRequestDto dto) {
     return assetFixedDecreaseService.saveOrUpdate(null,dto);
 }
 //sua
 // Update
 @PutMapping("/{id}")
 public AssetFixedDecreaseEntity update(@PathVariable Integer id,
                                        @RequestBody AssetFixedDecreaseRequestDto dto) {
     return assetFixedDecreaseService.saveOrUpdate(id, dto);
 }
}
