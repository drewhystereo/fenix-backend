package com.fenix.order_fulfillment_platform.dto.request;

import java.util.List;
import java.util.UUID;

public class CreateOrderRequest {

    public UUID storeId;

    public String externalOrderId;

    public String externalOrderNumber;

    public String customerEmail;

    public String currency;

    public List<CreateOrderItemRequest> items;
}
