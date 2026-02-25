package com.example.multisede.infrastruture.dto;

import com.example.multisede.domain.enums.Store;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VentaResponseDto {

    private Long id;

    private String skuId;

    private int quantity;

    private BigDecimal total;

    private String store;

    private LocalDateTime createdAt;
}
