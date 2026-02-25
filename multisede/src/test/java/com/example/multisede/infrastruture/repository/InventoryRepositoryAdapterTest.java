package com.example.multisede.infrastruture.repository;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.infrastruture.repository.adapter.InventoryRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class InventoryRepositoryAdapterTest {

    @Autowired
    private InventoryRepositoryAdapter repositoryAdapter;

    private Inventory buildInventory(String skuId) {
        return Inventory.builder()
                .skuId(skuId)
                .store(Store.BOGOTA)
                .stock(100)
                .price(BigDecimal.valueOf(15000))
                .build();
    }

    @Test
    void shouldSaveInventory() {
        Inventory inventory = buildInventory("SKU-1");

        Inventory saved = repositoryAdapter.save(inventory);

        assertNotNull(saved);
        assertEquals("SKU-1", saved.getSkuId());
        assertEquals(Store.BOGOTA, saved.getStore());
        assertEquals(100, saved.getStock());
    }

    @Test
    void shouldSaveAndFindInventoryBySkuAndStore() {
        Inventory inventory = buildInventory("SKU-2");
        repositoryAdapter.save(inventory);

        Optional<Inventory> result =
                repositoryAdapter.findBySkuIdAndStore("SKU-2", Store.BOGOTA);

        assertTrue(result.isPresent());

        Inventory found = result.get();
        assertEquals("SKU-2", found.getSkuId());
        assertEquals(Store.BOGOTA, found.getStore());
        assertEquals(100, found.getStock());
        assertEquals(new BigDecimal("15000"), found.getPrice());
    }

    @Test
    void shouldReturnEmptyWhenInventoryNotExists() {
        Optional<Inventory> result =
                repositoryAdapter.findBySkuIdAndStore("NO-EXISTE", Store.BOGOTA);

        assertTrue(result.isEmpty());
    }

}
