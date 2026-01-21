package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {

    @Query("SELECT o FROM Order o WHERE o.id = :id AND o.tenantId = :tenantId")
    Optional<Order> findByIdAndTenant(@Param("id") UUID id,
                                      @Param("tenantId") UUID tenantId);

    @Query("SELECT o FROM Order o WHERE o.tenantId = :tenantId ORDER BY o.createdAt DESC")
    List<Order> findAllByTenant(@Param("tenantId") UUID tenantId);
}
