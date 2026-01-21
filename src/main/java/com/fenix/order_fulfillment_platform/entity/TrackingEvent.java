package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import com.fenix.order_fulfillment_platform.entity.enums.EventSource;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tracking_events")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "tracking_event_id", columnDefinition = "BINARY(16)"))
public class TrackingEvent extends BaseEntity {

    @Column(name = "tracking_id", columnDefinition = "BINARY(16)")
    private UUID trackingId;

    @Column(name = "event_time")
    private LocalDateTime eventTime;

    @Column(name = "event_code")
    private String eventCode;

    @Column(name = "event_description")
    private String eventDescription;

    private String eventCity;
    private String eventState;
    private String eventCountry;
    private String eventZip;

    @Enumerated(EnumType.STRING)
    private EventSource source;

    private String eventHash;

}
