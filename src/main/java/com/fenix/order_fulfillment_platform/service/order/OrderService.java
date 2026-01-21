package com.fenix.order_fulfillment_platform.service.order;

import com.fenix.order_fulfillment_platform.dto.request.CreateOrderRequest;
import com.fenix.order_fulfillment_platform.dto.request.UpdateOrderRequest;
import com.fenix.order_fulfillment_platform.dto.response.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {

    OrderResponse create(CreateOrderRequest request);

    OrderResponse getById(UUID id);

    List<OrderResponse> getAll();

    OrderResponse update(UUID id, UpdateOrderRequest request);

    void delete(UUID id);
}
