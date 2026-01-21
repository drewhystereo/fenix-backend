package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import com.fenix.order_fulfillment_platform.entity.enums.TrackingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tracking")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "tracking_id", columnDefinition = "BINARY(16)"))
public class Tracking extends BaseEntity {

    @Column(name = "fulfillment_id", columnDefinition = "BINARY(16)")
    private UUID fulfillmentId;

    private String trackingNumber;

    private String trackingUrl;

    private String carrier;

    @Enumerated(EnumType.STRING)
    @Column(name = "tracking_status")
    private TrackingStatus status;

    @Column(name = "is_primary")
    private Boolean primary;

    private LocalDateTime lastEventAt;

}
