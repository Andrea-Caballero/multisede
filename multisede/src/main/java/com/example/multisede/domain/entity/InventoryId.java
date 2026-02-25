package com.example.multisede.domain.entity;

import com.example.multisede.domain.enums.Store;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class InventoryId implements Serializable{

    @Column(name = "sku_id", nullable = false)
    private String skuId;

    @Enumerated(EnumType.STRING)
    @Column(name = "store", nullable = false)
    private Store store;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof InventoryId)) return false;
        InventoryId that = (InventoryId) o;
        return Objects.equals(skuId, that.skuId)
                && store == that.store;
    }

    @Override
    public int hashCode() {
        return Objects.hash(skuId, store);
    }
}

