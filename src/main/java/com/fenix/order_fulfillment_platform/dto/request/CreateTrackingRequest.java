package com.fenix.order_fulfillment_platform.dto.request;

import java.util.UUID;

public class CreateTrackingRequest {

    public UUID fulfillmentId;

    public String trackingNumber;

    public String trackingUrl;

    public String carrier;

    public Boolean primary;
}
