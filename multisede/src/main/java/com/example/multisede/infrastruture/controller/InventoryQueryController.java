package com.example.multisede.infrastruture.controller;

import com.example.multisede.aplication.service.InventoryQueryService;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryQueryPortIn;
import com.example.multisede.infrastruture.dto.InventoryResponseDto;
import com.example.multisede.infrastruture.mapper.InventoryMapperDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@AllArgsConstructor
@Slf4j
public class InventoryQueryController {

    private final InventoryQueryPortIn inventoryPortIn;

    private final InventoryQueryService inventoryQueryService;

    @GetMapping("/{store}/{skuId}")
    public ResponseEntity<InventoryResponseDto> getInventory(
            @PathVariable String store,
            @PathVariable String skuId) {

        Store storeEnum = Store.valueOf(store.toUpperCase());

        return inventoryPortIn.findInventory(skuId, storeEnum)
                .map(InventoryMapperDto::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{skuId}")
    public ResponseEntity<List<InventoryResponseDto>> getBySku(
            @PathVariable String skuId
    ) {
        List<InventoryResponseDto> response =
                inventoryQueryService.getInventoryBySku(skuId)
                        .stream()
                        .map(InventoryResponseDto::fromDomain)
                        .toList();

        return ResponseEntity.ok(response);
    }
}
