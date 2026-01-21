package com.fenix.order_fulfillment_platform.entity;

import com.fenix.order_fulfillment_platform.entity.base.BaseEntity;
import com.fenix.order_fulfillment_platform.entity.enums.TenantStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tenant")
@AttributeOverride(name = "id", column = @Column(name = "tenant_id", columnDefinition = "BINARY(16)"))
@AttributeOverride(name = "tenantId", column = @Column(name = "tenant_id", insertable = false, updatable = false))
@Getter
@Setter
public class Tenant extends BaseEntity {

    @Column(name = "tenant_name", nullable = false, unique = true)
    private String tenantName;

    @Enumerated(EnumType.STRING)
    private TenantStatus status;
}
