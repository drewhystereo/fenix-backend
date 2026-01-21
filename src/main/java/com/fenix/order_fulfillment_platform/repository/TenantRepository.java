package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TenantRepository extends JpaRepository<Tenant, UUID> {
}
