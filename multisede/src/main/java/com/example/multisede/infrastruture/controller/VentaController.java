package com.example.multisede.infrastruture.controller;

import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.port.in.VentaInterfacePortIn;
import com.example.multisede.infrastruture.dto.VentaRequestDto;
import com.example.multisede.infrastruture.dto.VentaResponseDto;
import com.example.multisede.infrastruture.mapper.VentaMapperDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ventas")
@AllArgsConstructor
public class VentaController {

    private final VentaInterfacePortIn ventaInterfacePortIn;


    @PostMapping
    public ResponseEntity<VentaResponseDto> registrarVenta(
           @Valid @RequestBody VentaRequestDto requestDto) {

        Venta venta = VentaMapperDto.toDomain(requestDto);

        Venta ventaGuardada = ventaInterfacePortIn.registrarVenta(venta);

        VentaResponseDto responseDto =
                VentaMapperDto.toResponseDto(ventaGuardada);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseDto);
    }
}
