package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import com.fenix.order_fulfillment_platform.entity.enums.StorePlatform;
import com.fenix.order_fulfillment_platform.entity.enums.StoreStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "store")
@AttributeOverride(name = "id", column = @Column(name = "store_id", columnDefinition = "BINARY(16)"))
@Getter
@Setter
public class Store extends BaseEntity {

    @Column(name = "store_code", nullable = false)
    private String storeCode;

    @Column(name = "store_name", nullable = false)
    private String storeName;

    @Enumerated(EnumType.STRING)
    private StorePlatform platform;

    private String timezone;

    private String currency;

    @Enumerated(EnumType.STRING)
    private StoreStatus status;
}

