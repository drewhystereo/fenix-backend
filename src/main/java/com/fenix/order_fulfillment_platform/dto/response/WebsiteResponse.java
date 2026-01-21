package com.fenix.order_fulfillment_platform.dto.response;

import com.fenix.order_fulfillment_platform.entity.enums.PlatformType;
import lombok.Data;

import java.util.UUID;

@Data
public class WebsiteResponse {

    private UUID id;

    private String domain;

    private PlatformType platformType;
}
