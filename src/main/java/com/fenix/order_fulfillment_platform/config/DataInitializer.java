package com.fenix.order_fulfillment_platform.config;

import com.fenix.order_fulfillment_platform.entity.Store;
import com.fenix.order_fulfillment_platform.entity.Tenant;
import com.fenix.order_fulfillment_platform.entity.enums.StorePlatform;
import com.fenix.order_fulfillment_platform.entity.enums.StoreStatus;
import com.fenix.order_fulfillment_platform.entity.enums.TenantStatus;
import com.fenix.order_fulfillment_platform.repository.StoreRepository;
import com.fenix.order_fulfillment_platform.repository.TenantRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DataInitializer {
    
    private final TenantRepository tenantRepository;
    private final StoreRepository storeRepository;
    
    public DataInitializer(TenantRepository tenantRepository, StoreRepository storeRepository) {
        this.tenantRepository = tenantRepository;
        this.storeRepository = storeRepository;
    }
    
    @PostConstruct
    public void initialize() {
        // Check if default tenant exists
        if (!tenantRepository.existsById(UUID.fromString("550e8400-e29b-41d4-a716-446655440001"))) {
            Tenant defaultTenant = new Tenant();
            defaultTenant.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440001"));
            defaultTenant.setTenantName("Default Organization");
            defaultTenant.setStatus(TenantStatus.ACTIVE);
            // Manually set timestamps to avoid null constraint issues
            defaultTenant.setCreatedAt(java.time.LocalDateTime.now());
            defaultTenant.setUpdatedAt(java.time.LocalDateTime.now());
            tenantRepository.save(defaultTenant);
        }
        
        // Check if default store exists and create it
        UUID defaultStoreId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        if (!storeRepository.existsById(defaultStoreId)) {
            Store defaultStore = new Store();
            defaultStore.setId(defaultStoreId);
            defaultStore.setStoreCode("DEFAULT-001");
            defaultStore.setStoreName("Default Store");
            defaultStore.setPlatform(com.fenix.order_fulfillment_platform.entity.enums.StorePlatform.SHOPIFY);
            defaultStore.setStatus(com.fenix.order_fulfillment_platform.entity.enums.StoreStatus.ACTIVE);
            defaultStore.setTenantId(UUID.fromString("550e8400-e29b-41d4-a716-446655440001"));
            defaultStore.setCreatedAt(java.time.LocalDateTime.now());
            defaultStore.setUpdatedAt(java.time.LocalDateTime.now());
            storeRepository.save(defaultStore);
        }
    }
}
