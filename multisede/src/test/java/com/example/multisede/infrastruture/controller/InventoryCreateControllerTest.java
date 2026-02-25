package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.infrastruture.dto.InventoryRequestDto;
import com.example.multisede.infrastruture.dto.InventoryResponseDto;
import com.example.multisede.infrastruture.mapper.InventoryMapperDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryCreateControllerTest {

    @Mock
    private InventoryCommandPortIn inventoryPortIn;

    @InjectMocks
    private InventoryCreateController inventoryCreateController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createInventory_ShouldCallInventoryPortInAndReturnCreatedInventory() {
        // Arrange
        InventoryRequestDto request = new InventoryRequestDto();
        request.setSkuId("12345");
        request.setStore(Store.BOGOTA);
        request.setStock(10);
        request.setPrice(BigDecimal.valueOf(100.0));

        Inventory inventory = Inventory.builder()
                .skuId(request.getSkuId())
                .store(request.getStore())
                .stock(request.getStock())
                .price(request.getPrice())
                .build(); // No inicializar updatedAt

        InventoryResponseDto responseDto = InventoryMapperDto.toResponseDto(inventory);

        when(inventoryPortIn.createInventory(any(Inventory.class)))
                .thenReturn(Inventory.builder()
                        .skuId(request.getSkuId())
                        .store(request.getStore())
                        .stock(request.getStock())
                        .price(request.getPrice())
                        .build());

        // Act
        ResponseEntity<InventoryResponseDto> response = inventoryCreateController.createInventory(request);

        // Assert
        verify(inventoryPortIn, times(1)).createInventory(any(Inventory.class));
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(responseDto.getSkuId(), response.getBody().getSkuId());
        assertEquals(responseDto.getStore(), response.getBody().getStore());
        assertEquals(responseDto.getStock(), response.getBody().getStock());
        assertEquals(responseDto.getPrice(), response.getBody().getPrice());
        // No comparar updatedAt porque puede ser null o generado automáticamente
    }
}
