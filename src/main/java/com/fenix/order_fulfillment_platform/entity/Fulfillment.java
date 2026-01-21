package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "fulfillments")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "fulfillment_id", columnDefinition = "BINARY(16)"))
public class Fulfillment extends BaseEntity {

    @Column(name = "order_id", columnDefinition = "BINARY(16)")
    private UUID orderId;

    @Column(name = "external_fulfillment_id")
    private String externalFulfillmentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "fulfillment_status")
    private FulfillmentStatus status;

    private String carrier;
    private String serviceLevel;
    private String shipFromLocation;

    private LocalDateTime shippedAt;
    private LocalDateTime deliveredAt;

    @Column(name = "raw_payload_json", columnDefinition = "json")
    private String rawPayloadJson;

}
