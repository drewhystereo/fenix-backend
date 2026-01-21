package com.fenix.order_fulfillment_platform.controller;

import com.fenix.order_fulfillment_platform.dto.request.CreateOrderRequest;
import com.fenix.order_fulfillment_platform.dto.request.UpdateOrderRequest;
import com.fenix.order_fulfillment_platform.dto.response.OrderResponse;
import com.fenix.order_fulfillment_platform.service.order.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // 1. Create Order
    @PostMapping
    public OrderResponse createOrder(@RequestBody CreateOrderRequest request) {
        return service.create(request);
    }

    // 2. Get Order by ID
    @GetMapping("/{orderId}")
    public OrderResponse getOrder(@PathVariable UUID orderId) {
        return service.getById(orderId);
    }

    // 3. List Orders (pagination + filters supported later)
    @GetMapping
    public List<OrderResponse> listOrders(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to
    ) {
        // pagination & filters can be implemented later
        return service.getAll();
    }

    // 4. Update Order
    @PutMapping("/{orderId}")
    public OrderResponse updateOrder(@PathVariable UUID orderId,
                                     @RequestBody UpdateOrderRequest request) {
        return service.update(orderId, request);
    }

    // 5. Delete Order
    @DeleteMapping("/{orderId}")
    public void deleteOrder(@PathVariable UUID orderId) {
        service.delete(orderId);
    }
}
