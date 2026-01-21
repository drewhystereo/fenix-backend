package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.Fulfillment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FulfillmentRepository extends JpaRepository<Fulfillment, UUID> {

    @Query("SELECT f FROM Fulfillment f WHERE f.id = :id AND f.tenantId = :tenantId")
    Optional<Fulfillment> findByIdAndTenant(@Param("id") UUID id,
                                            @Param("tenantId") UUID tenantId);

    @Query("SELECT f FROM Fulfillment f WHERE f.tenantId = :tenantId ORDER BY f.createdAt DESC")
    List<Fulfillment> findAllByTenant(@Param("tenantId") UUID tenantId);
}
