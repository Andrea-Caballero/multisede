package com.example.multisede.domain.entity;


import com.example.multisede.domain.enums.Store;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {

    private String skuId;
    private Store store;

    private BigDecimal price;
    private int stock;
    private LocalDateTime updatedAt;

    }

