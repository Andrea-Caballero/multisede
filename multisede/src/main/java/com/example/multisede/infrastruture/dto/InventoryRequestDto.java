package com.example.multisede.infrastruture.dto;

import com.example.multisede.domain.enums.Store;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InventoryRequestDto {

    @NotNull
    @Min(0)
    private int stock;

    @NotBlank
    private String skuId;

    @NotNull
    private Store store;


    @NotNull
    @PositiveOrZero
    private BigDecimal price;
}
