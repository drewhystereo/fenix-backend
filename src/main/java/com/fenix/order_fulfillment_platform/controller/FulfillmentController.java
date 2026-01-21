package com.fenix.order_fulfillment_platform.controller;

import com.fenix.order_fulfillment_platform.dto.request.CreateFulfillmentRequest;
import com.fenix.order_fulfillment_platform.dto.response.FulfillmentResponse;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentStatus;
import com.fenix.order_fulfillment_platform.service.fulfillment.FulfillmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/fulfillments")
public class FulfillmentController {

    private final FulfillmentService service;

    public FulfillmentController(FulfillmentService service) {
        this.service = service;
    }

    // 6. Create Fulfillment
    @PostMapping
    public FulfillmentResponse createFulfillment(@RequestBody CreateFulfillmentRequest request) {
        return service.create(request);
    }

    // 7. Get Fulfillment by ID
    @GetMapping("/{fulfillmentId}")
    public FulfillmentResponse getFulfillment(@PathVariable UUID fulfillmentId) {
        return service.getById(fulfillmentId);
    }

    // 8. List Fulfillments
    @GetMapping
    public List<FulfillmentResponse> listFulfillments(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) UUID orderId
    ) {
        return service.getAll();
    }

    // 9. Update Fulfillment status
    @PutMapping("/{fulfillmentId}")
    public FulfillmentResponse updateFulfillmentStatus(
            @PathVariable UUID fulfillmentId,
            @RequestParam FulfillmentStatus status
    ) {
        return service.updateStatus(fulfillmentId, status);
    }

    // 10. Delete Fulfillment
    @DeleteMapping("/{fulfillmentId}")
    public void deleteFulfillment(@PathVariable UUID fulfillmentId) {
        service.delete(fulfillmentId);
    }
}
