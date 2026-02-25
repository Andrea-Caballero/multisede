package com.example.multisede.aplication.service;

import com.example.multisede.domain.entity.Inventory;
import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.port.in.InventoryCommandPortIn;
import com.example.multisede.domain.port.in.InventoryQueryPortIn;
import com.example.multisede.domain.port.in.VentaInterfacePortIn;
import com.example.multisede.domain.port.out.VentaInterfacePortOut;
import com.example.multisede.infrastruture.exception.InsufficientStockException;
import com.example.multisede.infrastruture.exception.InventoryNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class VentaService implements VentaInterfacePortIn {

    private final VentaInterfacePortOut ventaInterfacePortOut;
    private final InventoryCommandPortIn inventoryCommandPortIn;
    private final InventoryQueryPortIn  inventoryQueryPortIn;

    @Override
    public Venta registrarVenta(Venta venta) {

        validarCantidad(venta);

        Inventory inventory = obternerInventario(venta);

        validarStockDisponible(inventory, venta);

        calcularTotal(venta, inventory);

        descontarStock( venta);

        setTimestampSiNoExiste(venta);

        return guardarVenta(venta);
    }

    private  void validarCantidad(Venta venta) {
        if (venta.getQuantity() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
    }

    private Inventory obternerInventario(Venta venta) {
        return inventoryQueryPortIn
                .findInventory(venta.getSkuId(), venta.getStore())
                .orElseThrow(() -> new InventoryNotFoundException(
                        "Producto no existe en la sede " + venta.getStore()
                ));
    }

    private void  validarStockDisponible(Inventory inventory, Venta venta) {
        if (inventory.getStock() < venta.getQuantity()){
            throw  new InsufficientStockException(
                    "Stock insuficiente en la sede " + venta.getStore());
        }
    }

    private void calcularTotal(Venta venta, Inventory inventory) {
        BigDecimal total = inventory.getPrice()
                .multiply(BigDecimal.valueOf(venta.getQuantity()));

        venta.setTotal(total);
    }

    private void descontarStock( Venta venta){
        inventoryCommandPortIn.inventoryStock(
                venta.getSkuId(),
                venta.getStore(),
                -venta.getQuantity()
        );
    }

    private void setTimestampSiNoExiste(Venta venta) {
        if (venta.getCreatedAt() == null) {
            venta.setCreatedAt(LocalDateTime.now());
        }
    }

    private Venta guardarVenta(Venta venta) {
        return ventaInterfacePortOut.saveVenta(venta);
    }
}