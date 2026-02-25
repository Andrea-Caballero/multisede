package com.example.multisede.infrastruture.repository.adapter;


import com.example.multisede.domain.entity.InventoryId;
import com.example.multisede.domain.enums.Store;
import com.example.multisede.infrastruture.repository.entity.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public  interface InventoryJpa extends JpaRepository<InventoryEntity, InventoryId> {

        Optional<InventoryEntity> findByIdSkuIdAndIdStore(String skuId, Store store);

        List<InventoryEntity> findByIdSkuId(String skuId);
}
