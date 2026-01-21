package com.fenix.order_fulfillment_platform.dto.request;

import java.math.BigDecimal;

public class CreateOrderItemRequest {

    public String externalLineItemId;

    public String sku;

    public String title;

    public Integer quantityOrdered;

    public BigDecimal unitPrice;
}
