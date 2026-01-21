package com.fenix.order_fulfillment_platform.controller;

import com.fenix.order_fulfillment_platform.dto.request.AddTrackingEventRequest;
import com.fenix.order_fulfillment_platform.dto.request.CreateTrackingRequest;
import com.fenix.order_fulfillment_platform.dto.response.TrackingResponse;
import com.fenix.order_fulfillment_platform.service.tracking.TrackingService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    private final TrackingService service;

    public TrackingController(TrackingService service) {
        this.service = service;
    }

    // Create tracking
    @PostMapping
    public TrackingResponse createTracking(@RequestBody CreateTrackingRequest request) {
        return service.createTracking(request);
    }

    // Add tracking event
    @PostMapping("/{trackingId}/events")
    public TrackingResponse addEvent(@PathVariable UUID trackingId,
                                     @RequestBody AddTrackingEventRequest request) {
        return service.addEvent(trackingId, request);
    }

    // Get tracking
    @GetMapping("/{trackingId}")
    public TrackingResponse getTracking(@PathVariable UUID trackingId) {
        return service.getById(trackingId);
    }
}
