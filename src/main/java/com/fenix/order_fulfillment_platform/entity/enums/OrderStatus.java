package com.fenix.order_fulfillment_platform.entity.enums;

public enum OrderStatus {
    CREATED,
    CONFIRMED,
    CANCELLED,
    FULFILLED,
    // Additional statuses that might exist in database
    UNKNOWN,
    PENDING,
    PROCESSING
}
