package com.fenix.order_fulfillment_platform.service.order;

import com.fenix.order_fulfillment_platform.config.tenant.TenantContext;
import com.fenix.order_fulfillment_platform.dto.request.CreateOrderItemRequest;
import com.fenix.order_fulfillment_platform.dto.request.CreateOrderRequest;
import com.fenix.order_fulfillment_platform.dto.request.UpdateOrderRequest;
import com.fenix.order_fulfillment_platform.dto.response.OrderItemResponse;
import com.fenix.order_fulfillment_platform.dto.response.OrderResponse;
import com.fenix.order_fulfillment_platform.entity.Order;
import com.fenix.order_fulfillment_platform.entity.OrderItem;
import com.fenix.order_fulfillment_platform.entity.enums.FinancialStatus;
import com.fenix.order_fulfillment_platform.entity.enums.FulfillmentState;
import com.fenix.order_fulfillment_platform.entity.enums.OrderStatus;
import com.fenix.order_fulfillment_platform.exception.ResourceNotFoundException;
import com.fenix.order_fulfillment_platform.repository.OrderRepository;
import com.fenix.order_fulfillment_platform.util.CurrencyValidator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;

    public OrderServiceImpl(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public OrderResponse create(CreateOrderRequest request) {

        // Validate currency
        if (!CurrencyValidator.isSupported(request.currency)) {
            throw new IllegalArgumentException("Unsupported currency: " + request.currency + 
                ". Supported currencies: " + CurrencyValidator.getSupportedCurrencies());
        }

        Order order = new Order();
        order.setTenantId(TenantContext.getTenant());
        order.setStoreId(request.storeId);
        order.setExternalOrderId(request.externalOrderId);
        order.setExternalOrderNumber(request.externalOrderNumber);
        order.setCustomerEmail(request.customerEmail);
        order.setCurrency(request.currency);

        // set initial statuses using the correct enums (not nested types)
        order.setOrderStatus(OrderStatus.CREATED);
        order.setFinancialStatus(FinancialStatus.UNKNOWN);
        order.setFulfillmentStatus(FulfillmentState.UNKNOWN);

        BigDecimal total = BigDecimal.ZERO;

        if (request.items != null && !request.items.isEmpty()) {
            List<OrderItem> items = new ArrayList<>();
            for (CreateOrderItemRequest i : request.items) {
                OrderItem item = new OrderItem();
                item.setTenantId(TenantContext.getTenant());
                item.setExternalLineItemId(i.externalLineItemId);
                item.setSku(i.sku);
                item.setTitle(i.title);
                item.setQuantityOrdered(i.quantityOrdered != null ? i.quantityOrdered : 0);
                item.setUnitPrice(i.unitPrice != null ? i.unitPrice : BigDecimal.ZERO);
                item.setOrder(order);

                total = total.add(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantityOrdered())));
                items.add(item);
            }
            order.setItems(items);
        }

        order.setOrderTotalAmount(total);

        repository.save(order);

        return map(order);
    }

    @Override
    public OrderResponse getById(UUID id) {
        return map(find(id));
    }

    @Override
    public List<OrderResponse> getAll() {
        return repository.findAllByTenant(TenantContext.getTenant())
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse update(UUID id, UpdateOrderRequest request) {

        Order order = find(id);

        if (request.orderStatus != null) {
            order.setOrderStatus(request.orderStatus);
        }
        if (request.financialStatus != null) {
            order.setFinancialStatus(request.financialStatus);
        }
        if (request.fulfillmentStatus != null) {
            order.setFulfillmentStatus(request.fulfillmentStatus);
        }
        if (request.customerEmail != null) {
            order.setCustomerEmail(request.customerEmail);
        }
        // Set rawPayloadJson to avoid null constraint issues
        order.setRawPayloadJson("{}");
        
        repository.save(order);
        return map(order);
    }

    @Override
    public void delete(UUID id) {
        repository.delete(find(id));
    }

    private Order find(UUID id) {
        return repository.findByIdAndTenant(id, TenantContext.getTenant())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    private OrderResponse map(Order o) {
        OrderResponse r = new OrderResponse();
        r.id = o.getId();
        r.storeId = o.getStoreId();
        r.externalOrderId = o.getExternalOrderId();
        r.externalOrderNumber = o.getExternalOrderNumber();
        r.orderStatus = o.getOrderStatus();
        r.financialStatus = o.getFinancialStatus();
        r.fulfillmentStatus = o.getFulfillmentStatus();
        r.customerEmail = o.getCustomerEmail();
        r.orderTotalAmount = o.getOrderTotalAmount();
        r.currency = o.getCurrency();
        r.orderCreatedAt = o.getCreatedAt();
        r.orderUpdatedAt = o.getUpdatedAt();

        if (o.getItems() != null) {
            r.items = o.getItems().stream().map(i -> {
                OrderItemResponse ir = new OrderItemResponse();
                ir.id = i.getId();
                ir.externalLineItemId = i.getExternalLineItemId();
                ir.sku = i.getSku();
                ir.title = i.getTitle();
                ir.quantityOrdered = i.getQuantityOrdered();
                ir.unitPrice = i.getUnitPrice();
                return ir;
            }).collect(Collectors.toList());
        }

        return r;
    }
}
