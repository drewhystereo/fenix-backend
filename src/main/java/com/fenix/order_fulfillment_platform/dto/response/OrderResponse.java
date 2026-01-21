package com.fenix.order_fulfillment_platform.dto.response;

import com.fenix.order_fulfillment_platform.entity.enums.FinancialStatus;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentState;
import com.fenix.order_fulfillment_platform.entity.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class OrderResponse {

    public UUID id;

    public UUID storeId;

    public String externalOrderId;

    public String externalOrderNumber;

    public OrderStatus orderStatus;

    public FinancialStatus financialStatus;

    public FulfillmentState fulfillmentStatus;

    public String customerEmail;

    public BigDecimal orderTotalAmount;

    public String currency;

    public LocalDateTime orderCreatedAt;

    public LocalDateTime orderUpdatedAt;

    public List<OrderItemResponse> items;
}
