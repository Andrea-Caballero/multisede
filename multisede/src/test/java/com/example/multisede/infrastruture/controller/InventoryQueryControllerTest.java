package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryQueryPortIn;
import com.example.multisede.infrastruture.dto.InventoryResponseDto;
import com.example.multisede.infrastruture.mapper.InventoryMapperDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class InventoryQueryControllerTest {

    @Mock
    private InventoryQueryPortIn inventoryPortIn;

    @InjectMocks
    private InventoryQueryController inventoryQueryController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getInventory_ShouldReturnInventoryResponseDto_WhenInventoryExists() {
        // Arrange
        String store = "BOGOTA";
        String skuId = "12345";
        Inventory inventory = Inventory.builder()
                .skuId("SKU123")
                .store(Store.BOGOTA)
                .stock(10)
                .price(BigDecimal.valueOf(100.0))
                .build();

        InventoryResponseDto responseDto = InventoryMapperDto.toResponseDto(inventory);

        when(inventoryPortIn.findInventory(skuId, Store.BOGOTA))
                .thenReturn(Optional.of(inventory));

        // Act
        ResponseEntity<InventoryResponseDto> response = inventoryQueryController.getInventory(store, skuId);

        // Assert
        assertEquals(ResponseEntity.ok(responseDto), response);
        verify(inventoryPortIn, times(1)).findInventory(skuId, Store.BOGOTA);
    }

    @Test
    void getInventory_ShouldReturnNotFound_WhenInventoryDoesNotExist() {
        // Arrange
        String store = "BOGOTA";
        String skuId = "12345";

        when(inventoryPortIn.findInventory(skuId, Store.BOGOTA))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<InventoryResponseDto> response = inventoryQueryController.getInventory(store, skuId);

        // Assert
        assertEquals(ResponseEntity.notFound().build(), response);
        verify(inventoryPortIn, times(1)).findInventory(skuId, Store.BOGOTA);
    }
}
