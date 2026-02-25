package com.example.multisede.aplication.service;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.out.InventoryInterfacePortOut;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class InventoryQueryServiceTest {

    @Mock
    private InventoryInterfacePortOut inventoryPortOut;

    @InjectMocks
    private InventoryQueryService inventoryQueryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindInventory() {

        String skuId = "12345";
        Store store = Store.BOGOTA;
        Inventory inventory = new Inventory();
        when(inventoryPortOut.findBySkuIdAndStore(eq(skuId), eq(store))).thenReturn(Optional.of(inventory));

        Optional<Inventory> result = inventoryQueryService.findInventory(skuId, store);

        assertEquals(Optional.of(inventory), result);
    }
}
