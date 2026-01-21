package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import com.fenix.order_fulfillment_platform.entity.enums.FinancialStatus;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentState;
import com.fenix.order_fulfillment_platform.entity.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Getter
@Setter
@AttributeOverrides({
        @AttributeOverride(name = "id", column = @Column(name = "order_id", columnDefinition = "BINARY(16)")),
        @AttributeOverride(name = "createdAt", column = @Column(name = "order_created_at")),
        @AttributeOverride(name = "updatedAt", column = @Column(name = "order_updated_at"))
})
public class Order extends BaseEntity {

    @Column(name = "store_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID storeId;

    @Column(name = "external_order_id", nullable = false)
    private String externalOrderId;

    @Column(name = "external_order_number")
    private String externalOrderNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "financial_status", nullable = false)
    private FinancialStatus financialStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "fulfillment_status", nullable = false)
    private FulfillmentState fulfillmentStatus;

    private String customerEmail;

    @Column(name = "order_total_amount", precision = 12, scale = 2)
    private BigDecimal orderTotalAmount;

    @Column(name = "currency", columnDefinition = "char(3)")
    private String currency;

    @Column(name = "ingested_at", insertable = false, updatable = false)
    private LocalDateTime ingestedAt;

    @Column(name = "raw_payload_json", columnDefinition = "json")
    private String rawPayloadJson;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> items;

}
