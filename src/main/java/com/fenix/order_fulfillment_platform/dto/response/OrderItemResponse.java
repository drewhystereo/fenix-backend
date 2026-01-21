package com.fenix.order_fulfillment_platform.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public class OrderItemResponse {

    public UUID id;

    public String externalLineItemId;

    public String sku;

    public String title;

    public Integer quantityOrdered;

    public BigDecimal unitPrice;
}
