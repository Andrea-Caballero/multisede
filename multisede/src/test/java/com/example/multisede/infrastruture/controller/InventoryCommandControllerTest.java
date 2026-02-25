package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.infrastruture.dto.InventoryRequestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class InventoryCommandControllerTest {

    @Mock
    private InventoryCommandPortIn inventoryPortIn;

    @InjectMocks
    private InventoryCommandController inventoryCommandController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void adjustStock_ShouldCallInventoryPortInAndReturnNoContent() {
        // Arrange
        String store = "BOGOTA";
        String skuId = "12345";
        InventoryRequestDto request = new InventoryRequestDto();
        request.setStock(10);

        doNothing().when(inventoryPortIn).inventoryStock(skuId, Store.BOGOTA, request.getStock());

        // Act
        ResponseEntity<Void> response = inventoryCommandController.adjustStock(store, skuId, request);

        // Assert
        verify(inventoryPortIn, times(1)).inventoryStock(skuId, Store.BOGOTA, request.getStock());
        assertEquals(ResponseEntity.noContent().build(), response);
    }
}
