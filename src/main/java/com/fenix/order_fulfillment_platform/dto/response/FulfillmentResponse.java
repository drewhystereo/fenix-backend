package com.fenix.order_fulfillment_platform.dto.response;

import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class FulfillmentResponse {

    public UUID id;

    public UUID orderId;

    public String externalFulfillmentId;

    public FulfillmentStatus status;

    public String carrier;

    public String serviceLevel;

    public String shipFromLocation;

    public LocalDateTime shippedAt;

    public LocalDateTime deliveredAt;

    public LocalDateTime createdAt;
}
