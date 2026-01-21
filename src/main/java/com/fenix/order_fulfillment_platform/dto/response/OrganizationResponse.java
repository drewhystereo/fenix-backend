package com.fenix.order_fulfillment_platform.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class OrganizationResponse {

    private UUID id;

    private String name;
}
