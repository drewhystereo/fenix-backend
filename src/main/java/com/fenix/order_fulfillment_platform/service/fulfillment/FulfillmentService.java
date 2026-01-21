package com.fenix.order_fulfillment_platform.service.fulfillment;

import com.fenix.order_fulfillment_platform.dto.request.CreateFulfillmentRequest;
import com.fenix.order_fulfillment_platform.dto.response.FulfillmentResponse;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentStatus;

import java.util.List;
import java.util.UUID;

public interface FulfillmentService {

    FulfillmentResponse create(CreateFulfillmentRequest request);

    FulfillmentResponse getById(UUID id);

    List<FulfillmentResponse> getAll();

    FulfillmentResponse updateStatus(UUID id, FulfillmentStatus status);

    void delete(UUID id);
}
