package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.infrastruture.dto.InventoryRequestDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@AllArgsConstructor
public class InventoryCommandController {

    private final InventoryCommandPortIn inventoryPortIn;

    @PatchMapping("/{store}/{skuId}/stock")
    public ResponseEntity<Void> adjustStock(
            @PathVariable String store,
            @PathVariable String skuId,
            @RequestBody InventoryRequestDto request) {

        Store storeEnum = Store.valueOf(store.toUpperCase());

        inventoryPortIn.inventoryStock(
                skuId,
                storeEnum,
                request.getStock()
        );

        return ResponseEntity.noContent().build();
    }
}
