package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.port.in.VentaInterfacePortIn;
import com.example.multisede.infrastruture.dto.VentaRequestDto;
import com.example.multisede.infrastruture.dto.VentaResponseDto;
import com.example.multisede.infrastruture.mapper.VentaMapperDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VentaControllerTest {

    @Mock
    private VentaInterfacePortIn ventaInterfacePortIn;

    @InjectMocks
    private VentaController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("POST /ventas - Registro exitoso de venta")
    void registrarVenta_Success() {
        VentaRequestDto request = VentaRequestDto.builder()
                .skuId("SKU123")
                .quantity(5)
                .store("BOGOTA")
                .build();

        Venta venta = VentaMapperDto.toDomain(request);
        Venta ventaGuardada = Venta.builder()
                .skuId(venta.getSkuId())
                .quantity(venta.getQuantity())
                .store(venta.getStore())
                .total(BigDecimal.valueOf(100.0))
                .build();

        when(ventaInterfacePortIn.registrarVenta(any(Venta.class))).thenReturn(ventaGuardada);

        ResponseEntity<VentaResponseDto> response = controller.registrarVenta(request);

        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(request.getSkuId(), response.getBody().getSkuId());
        assertEquals(request.getQuantity(), response.getBody().getQuantity());
        assertEquals(request.getStore(), response.getBody().getStore());
        assertEquals(BigDecimal.valueOf(100.0), response.getBody().getTotal());
    }

    @Test
    @DisplayName("POST /ventas - Error de validación")
    void registrarVenta_ValidationError() {

        VentaRequestDto request = VentaRequestDto.builder()
                .skuId("")
                .quantity(5)
                .store("BOGOTA")
                .build();


    }
}
