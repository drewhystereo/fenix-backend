package com.fenix.order_fulfillment_platform.controller;

import com.fenix.order_fulfillment_platform.entity.Tenant;
import com.fenix.order_fulfillment_platform.repository.TenantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantRepository repository;

    public TenantController(TenantRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Tenant> getAllTenants() {
        return repository.findAll();
    }

    @PostMapping
    public Tenant createTenant(@RequestBody Tenant tenant) {
        return repository.save(tenant);
    }

    @GetMapping("/{tenantId}")
    public Tenant getTenant(@PathVariable UUID tenantId) {
        return repository.findById(tenantId).orElseThrow();
    }
}
