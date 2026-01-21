package com.fenix.order_fulfillment_platform.service.tracking;

import com.fenix.order_fulfillment_platform.dto.request.AddTrackingEventRequest;
import com.fenix.order_fulfillment_platform.dto.request.CreateTrackingRequest;
import com.fenix.order_fulfillment_platform.dto.response.TrackingResponse;

import java.util.UUID;

public interface TrackingService {

    TrackingResponse createTracking(CreateTrackingRequest request);

    TrackingResponse addEvent(UUID trackingId, AddTrackingEventRequest request);

    TrackingResponse getById(UUID trackingId);
}
