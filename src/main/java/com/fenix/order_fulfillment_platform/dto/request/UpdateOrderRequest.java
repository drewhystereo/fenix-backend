package com.fenix.order_fulfillment_platform.dto.request;

import com.fenix.order_fulfillment_platform.entity.enums.FinancialStatus;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentState;
import com.fenix.order_fulfillment_platform.entity.enums.OrderStatus;

public class UpdateOrderRequest {

    public OrderStatus orderStatus;

    public FinancialStatus financialStatus;

    public FulfillmentState fulfillmentStatus;

    public String customerEmail;
}
