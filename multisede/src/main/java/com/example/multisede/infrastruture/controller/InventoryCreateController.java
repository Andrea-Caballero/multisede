package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.infrastruture.dto.InventoryRequestDto;
import com.example.multisede.infrastruture.dto.InventoryResponseDto;
import com.example.multisede.infrastruture.mapper.InventoryMapperDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
@AllArgsConstructor
public class InventoryCreateController {

    private final InventoryCommandPortIn inventoryPortIn;

    @PostMapping
    public ResponseEntity<InventoryResponseDto> createInventory(
            @Valid @RequestBody InventoryRequestDto request) {

        System.out.println("Received request: " + request);

        Inventory inventory = Inventory.builder()
                .skuId(request.getSkuId())
                .store(request.getStore())
                .stock(request.getStock())
                .price(request.getPrice())
                .build();

        Inventory createdInventory =
                inventoryPortIn.createInventory(inventory);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(InventoryMapperDto.toResponseDto(createdInventory));
    }
}
