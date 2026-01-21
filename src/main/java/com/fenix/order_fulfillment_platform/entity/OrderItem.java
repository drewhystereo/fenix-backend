package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.Order;
import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@AttributeOverride(name = "id", column = @Column(name = "order_item_id", columnDefinition = "BINARY(16)"))
public class OrderItem extends BaseEntity {

    @Column(name = "external_line_item_id")
    private String externalLineItemId;

    private String sku;

    private String title;

    @Column(name = "quantity_ordered")
    private Integer quantityOrdered;

    @Column(name = "unit_price", precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @ManyToOne
    @JoinColumn(name = "order_id", columnDefinition = "BINARY(16)")
    private Order order;
}
