package com.example.multisede.aplication.service;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.entity.InventoryId;
import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.domain.port.in.InventoryQueryPortIn;
import com.example.multisede.domain.port.out.VentaInterfacePortOut;
import com.example.multisede.infrastruture.exception.InsufficientStockException;
import com.example.multisede.infrastruture.exception.InventoryNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentaServiceTest {

    @Mock
    private VentaInterfacePortOut ventaPortOut;

    @Mock
    private InventoryCommandPortIn inventoryPortIn;

    @Mock
    private InventoryQueryPortIn inventoryQueryPortIn;

    @InjectMocks
    private VentaService ventaService;

    @Test
    void debeRegistrarVentaCuandoHayStock() {

        String sku = "SKU123";
        Inventory inventory = Inventory.builder()
                .skuId(sku)
                .store(Store.BOGOTA)
                .stock(10)
                .price(new BigDecimal("20000"))
                .build();

        Venta venta = Venta.builder()
                .skuId(sku)
                .store(Store.BOGOTA)
                .quantity(3)
                .build();

        when(inventoryQueryPortIn.findInventory(sku, Store.BOGOTA))
                .thenReturn(Optional.of(inventory));

        when(ventaPortOut.saveVenta(any(Venta.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Venta resultado = ventaService.registrarVenta(venta);

        assertEquals(new BigDecimal("60000"), resultado.getTotal());

        verify(inventoryPortIn)
                .inventoryStock(sku, Store.BOGOTA, -3);
    }

    @Test
    void debeLanzarExcepcionCuandoNoHayStockSuficiente() {

        Inventory inventory = Inventory.builder()
                .skuId("SKU123")
                .store(Store.BOGOTA)
                .stock(2)
                .price(new BigDecimal("20000"))
                .build();

        Venta venta = Venta.builder()
                .skuId("ABC123")
                .store(Store.BOGOTA)
                .quantity(5)
                .build();

        when(inventoryQueryPortIn.findInventory("ABC123", Store.BOGOTA))
                .thenReturn(Optional.of(inventory));

        RuntimeException exception = assertThrows(
                InsufficientStockException.class,
                () -> ventaService.registrarVenta(venta)
        );

        assertTrue(exception.getMessage().contains("Stock insuficiente"));

        verify(inventoryPortIn, never())
                .inventoryStock(any(), any(), anyInt());

        verify(ventaPortOut, never())
                .saveVenta(any());
    }

    @Test
    void debeLanzarExcepcionCuandoProductoNoExiste() {

        Venta venta = Venta.builder()
                .skuId("ABC123")
                .store(Store.BOGOTA)
                .quantity(2)
                .build();

        when(inventoryQueryPortIn.findInventory("ABC123", Store.BOGOTA))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                InventoryNotFoundException.class,
                () -> ventaService.registrarVenta(venta)
        );

        assertTrue(exception.getMessage().contains("Producto no existe"));

        verify(ventaPortOut, never()).saveVenta(any());
        verify(inventoryPortIn, never())
                .inventoryStock(anyString(), any(), anyInt());
    }

    @Test
    void debeLanzarExcepcionCuandoCantidadEsMenorOIgualACero(){

        Venta venta = Venta.builder()
                .skuId("ABC123")
                .store(Store.BOGOTA)
                .quantity(0)
                .build();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> ventaService.registrarVenta(venta)
        );

        assertTrue(exception.getMessage().contains("La cantidad debe ser mayor que cero."));

       verifyNoInteractions(inventoryPortIn);
       verifyNoInteractions(ventaPortOut);
    }

}
