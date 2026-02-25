package com.example.multisede.infrastruture.repository.adapter;

import com.example.multisede.infrastruture.repository.entity.VentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaJpa extends JpaRepository<VentaEntity,Long> {
}
