package com.example.multisede.infrastruture.repository.mapper;

import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.infrastruture.repository.entity.VentaEntity;

public class VentaEntityMapper {
    private VentaEntityMapper() {}

    public static VentaEntity toEntity(Venta venta) {
        if (venta == null) return null;

        return VentaEntity.builder()
                .id(venta.getId())
                .skuId(venta.getSkuId())
                .store(venta.getStore())
                .quantity(venta.getQuantity())
                .total(venta.getTotal())
                .createdAt(venta.getCreatedAt())
                .build();
    }

    public static Venta toDomain(VentaEntity entity) {
        if (entity == null) return null;

        return Venta.builder()
                .id(entity.getId())
                .skuId(entity.getSkuId())
                .store(entity.getStore())
                .quantity(entity.getQuantity())
                .total(entity.getTotal())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
