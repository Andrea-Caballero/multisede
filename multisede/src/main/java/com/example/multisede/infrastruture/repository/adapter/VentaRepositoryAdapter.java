package com.example.multisede.infrastruture.repository.adapter;

import com.example.multisede.domain.entity.Venta;
import com.example.multisede.domain.port.out.VentaInterfacePortOut;
import com.example.multisede.infrastruture.repository.entity.VentaEntity;
import com.example.multisede.infrastruture.repository.mapper.VentaEntityMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class VentaRepositoryAdapter implements VentaInterfacePortOut {
    private final VentaJpa ventaJpa;

    @Override
    public Venta saveVenta(Venta venta) {

        VentaEntity entity = VentaEntityMapper.toEntity(venta);

        VentaEntity saved = ventaJpa.save(entity);

        return VentaEntityMapper.toDomain(saved);
    }
}
