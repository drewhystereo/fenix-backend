package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.TrackingEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TrackingEventRepository extends JpaRepository<TrackingEvent, UUID> {

    List<TrackingEvent> findByTrackingIdOrderByEventTimeAsc(UUID trackingId);
}
