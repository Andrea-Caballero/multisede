package com.example.multisede.infrastruture.mapper;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.infrastruture.dto.InventoryResponseDto;


public class InventoryMapperDto {
    private InventoryMapperDto(){}

    public static InventoryResponseDto toResponseDto(Inventory inventory) {

        InventoryResponseDto dto = new InventoryResponseDto();
        dto.setSkuId(inventory.getSkuId());
        dto.setStore(inventory.getStore().name());
        dto.setStock(inventory.getStock());
        dto.setPrice(inventory.getPrice());
        dto.setUpdatedAt(inventory.getUpdatedAt());

        return dto;
    }
}
