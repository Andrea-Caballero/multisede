package com.example.multisede.infrastruture.repository;

import com.example.multisede.domain.entity.InventoryId;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.infrastruture.repository.entity.InventoryEntity;
import com.example.multisede.infrastruture.repository.adapter.InventoryJpa;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@ComponentScan(basePackages = "com.example.multisede.infrastruture.repository.adapter")
@EntityScan(basePackages = {"com.example.multisede.infrastruture.repository.entity", "com.example.multisede.domain.entity"})
public class InventoryJpaTest {

    @Autowired
    InventoryJpa repository;

    @Test
    void saveAndFind() {
        InventoryId id = new InventoryId();
        id.setSkuId("SKU-1");
        id.setStore(Store.BOGOTA);

        InventoryEntity entity = InventoryEntity.builder()
                .id(id)
                .stock(10)
                .price(BigDecimal.valueOf(20000))
                .build();

        repository.save(entity);

        Optional<InventoryEntity> result =
                repository.findByIdSkuIdAndIdStore("SKU-1", Store.BOGOTA);

        assertTrue(result.isPresent());
        assertEquals(10, result.get().getStock());
    }

}
