package com.fenix.order_fulfillment_platform.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateFulfillmentRequest {

    public UUID orderId;

    public String externalFulfillmentId;

    public String carrier;

    public String serviceLevel;

    public String shipFromLocation;
}
