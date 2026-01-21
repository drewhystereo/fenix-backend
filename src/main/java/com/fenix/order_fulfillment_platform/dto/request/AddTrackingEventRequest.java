package com.fenix.order_fulfillment_platform.dto.request;

import com.fenix.order_fulfillment_platform.entity.enums.EventSource;

import java.time.LocalDateTime;

public class AddTrackingEventRequest {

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
