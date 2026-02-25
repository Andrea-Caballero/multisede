package com.example.multisede.infrastruture.dto;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponseDto {

    private String skuId;

    private String store;

    private int stock;

    private BigDecimal price;

    private LocalDateTime updatedAt;


    public static InventoryResponseDto fromDomain(Inventory inventory) {
        return InventoryResponseDto.builder()
                .skuId(inventory.getSkuId())
                .store(inventory.getStore().name())
                .stock(inventory.getStock())
                .price(inventory.getPrice())
                .updatedAt(inventory.getUpdatedAt())
                .build();
    }
}
