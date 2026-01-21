package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StoreRepository extends JpaRepository<Store, UUID> {

    List<Store> findByTenantId(UUID tenantId);
}
