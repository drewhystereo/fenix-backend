package com.fenix.order_fulfillment_platform.service.fulfillment;

import com.fenix.order_fulfillment_platform.config.tenant.TenantContext;
import com.fenix.order_fulfillment_platform.dto.request.CreateFulfillmentRequest;
import com.fenix.order_fulfillment_platform.dto.response.FulfillmentResponse;
import com.fenix.order_fulfillment_platform.entity.Fulfillment;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentStatus;
import com.fenix.order_fulfillment_platform.exception.ResourceNotFoundException;
import com.fenix.order_fulfillment_platform.repository.FulfillmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FulfillmentServiceImpl implements FulfillmentService {

    private final FulfillmentRepository repository;

    public FulfillmentServiceImpl(FulfillmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public FulfillmentResponse create(CreateFulfillmentRequest request) {

        Fulfillment f = new Fulfillment();
        f.setTenantId(TenantContext.getTenant());
        f.setOrderId(request.orderId);
        f.setExternalFulfillmentId(request.externalFulfillmentId);
        f.setCarrier(request.carrier);
        f.setServiceLevel(request.serviceLevel);
        f.setShipFromLocation(request.shipFromLocation);
        f.setStatus(FulfillmentStatus.CREATED);
        // Manually set timestamps to avoid null constraint issues
        LocalDateTime now = LocalDateTime.now();
        f.setCreatedAt(now);
        f.setUpdatedAt(now);

        repository.save(f);
        return map(f);
    }

    @Override
    public FulfillmentResponse getById(UUID id) {
        return map(find(id));
    }

    @Override
    public List<FulfillmentResponse> getAll() {
        return repository.findAllByTenant(TenantContext.getTenant())
                .stream().map(this::map).collect(Collectors.toList());
    }

    @Override
    public FulfillmentResponse updateStatus(UUID id, FulfillmentStatus status) {
        Fulfillment f = find(id);
        f.setStatus(status);
        repository.save(f);
        return map(f);
    }

    @Override
    public void delete(UUID id) {
        repository.delete(find(id));
    }

    private Fulfillment find(UUID id) {
        return repository.findByIdAndTenant(id, TenantContext.getTenant())
                .orElseThrow(() -> new ResourceNotFoundException("Fulfillment not found"));
    }

    private FulfillmentResponse map(Fulfillment f) {

        FulfillmentResponse r = new FulfillmentResponse();
        r.id = f.getId();
        r.orderId = f.getOrderId();
        r.externalFulfillmentId = f.getExternalFulfillmentId();
        r.status = f.getStatus();
        r.carrier = f.getCarrier();
        r.serviceLevel = f.getServiceLevel();
        r.shipFromLocation = f.getShipFromLocation();
        r.shippedAt = f.getShippedAt();
        r.deliveredAt = f.getDeliveredAt();
        r.createdAt = f.getCreatedAt();

        return r;
    }
}
