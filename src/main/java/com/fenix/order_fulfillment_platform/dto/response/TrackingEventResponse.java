package com.fenix.order_fulfillment_platform.dto.response;

import com.fenix.order_fulfillment_platform.entity.enums.EventSource;

import java.time.LocalDateTime;
import java.util.UUID;

public class TrackingEventResponse {

    public UUID id;

    public LocalDateTime eventTime;

    public String eventCode;

    public String eventDescription;

    public String eventCity;

    public String eventState;

    public String eventCountry;

    public String eventZip;

    public EventSource source;

    public String eventHash;
}
