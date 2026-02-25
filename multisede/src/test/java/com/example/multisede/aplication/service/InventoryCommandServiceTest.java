package com.example.multisede.aplication.service;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.out.InventoryInterfacePortOut;
import com.example.multisede.infrastruture.exception.StockInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryCommandServiceTest {

    @Mock
    private InventoryInterfacePortOut inventoryPortOut;

    @InjectMocks
    private InventoryCommandService inventoryCommandService;

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = Inventory.builder()
                .skuId("SKU123")
                .store(Store.BOGOTA)
                .stock(10)
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void testInventoryStock_Success() {
        when(inventoryPortOut.findBySkuIdAndStore("SKU123", Store.BOGOTA))
                .thenReturn(Optional.of(inventory));

        inventoryCommandService.inventoryStock("SKU123", Store.BOGOTA, 5);

        assertEquals(15, inventory.getStock());
        verify(inventoryPortOut, times(1)).save(inventory);
    }

    @Test
    void testInventoryStock_ThrowsStockInsuficienteException() {
        when(inventoryPortOut.findBySkuIdAndStore("SKU123", Store.BOGOTA))
                .thenReturn(Optional.of(inventory));

        assertThrows(StockInsuficienteException.class, () ->
                inventoryCommandService.inventoryStock("SKU123", Store.BOGOTA, -20)
        );

        verify(inventoryPortOut, never()).save(any());
    }

    @Test
    void testInventoryStock_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                inventoryCommandService.inventoryStock("SKU123", Store.BOGOTA, 0)
        );

        verify(inventoryPortOut, never()).save(any());
    }

    @Test
    void testCreateInventory_Success() {
        when(inventoryPortOut.save(any(Inventory.class))).thenReturn(inventory);

        Inventory createdInventory = inventoryCommandService.createInventory(inventory);

        assertNotNull(createdInventory);
        assertEquals("SKU123", createdInventory.getSkuId());
        verify(inventoryPortOut, times(1)).save(inventory);
    }

    @Test
    void testCreateInventory_ThrowsIllegalArgumentException() {
        inventory.setStock(-5);

        assertThrows(IllegalArgumentException.class, () ->
                inventoryCommandService.createInventory(inventory)
        );

        verify(inventoryPortOut, never()).save(any());
    }
}
