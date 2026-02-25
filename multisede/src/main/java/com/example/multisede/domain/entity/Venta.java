package com.example.multisede.domain.entity;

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
public class Venta {
    private Long id;

    private String skuId;

    private  int quantity;

    private BigDecimal total;

    private Store store;

    private LocalDateTime createdAt;


    public static Store parseStore(String value) {
        try {
            return Store.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Store inválido: " + value);
        }
    }

}
