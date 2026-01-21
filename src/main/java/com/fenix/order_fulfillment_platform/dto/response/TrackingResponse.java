package com.fenix.order_fulfillment_platform.dto.response;

import com.fenix.order_fulfillment_platform.entity.enums.TrackingStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class TrackingResponse {

    public UUID id;

    public UUID fulfillmentId;

    public String trackingNumber;

    public String trackingUrl;

    public String carrier;

    public TrackingStatus status;

    public Boolean primary;

    public LocalDateTime lastEventAt;

    public List<TrackingEventResponse> events;
}
