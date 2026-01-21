package com.fenix.order_fulfillment_platform.repository;

import com.fenix.order_fulfillment_platform.entity.Website;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WebsiteRepository extends JpaRepository<Website, UUID> {

    List<Website> findByOrganizationId(UUID organizationId);
}
