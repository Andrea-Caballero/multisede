package com.example.multisede.infrastruture.mapper;

import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.infrastruture.dto.VentaRequestDto;
import com.example.multisede.infrastruture.dto.VentaResponseDto;

import static com.example.multisede.domain.entity.Venta.parseStore;

public class VentaMapperDto {

    private VentaMapperDto(){}

    public static Venta toDomain(VentaRequestDto dto) {
        if (dto == null) return null;

        return Venta.builder()
                .skuId(dto.getSkuId())
                .store(parseStore(dto.getStore()))
                .quantity(dto.getQuantity())
                .build();
    }

    public static VentaResponseDto toResponseDto(Venta venta) {
        if (venta == null) return null;

        VentaResponseDto responseDto = new VentaResponseDto();
        responseDto.setId(venta.getId());
        responseDto.setSkuId(venta.getSkuId());
        responseDto.setStore(venta.getStore().name());
        responseDto.setQuantity(venta.getQuantity());
        responseDto.setTotal(venta.getTotal());
        responseDto.setCreatedAt(venta.getCreatedAt());

        return responseDto;
    }
}
