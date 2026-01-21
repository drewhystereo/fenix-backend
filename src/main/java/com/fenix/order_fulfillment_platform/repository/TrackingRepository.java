package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.Tracking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TrackingRepository extends JpaRepository<Tracking, UUID> {

    Optional<Tracking> findByFulfillmentId(UUID fulfillmentId);
}
