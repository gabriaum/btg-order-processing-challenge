package com.gabriaum.btgpactual.api.adapter.in.web;

import com.gabriaum.btgpactual.adapter.in.web.generated.api.OrdersApi;
import com.gabriaum.btgpactual.adapter.in.web.generated.model.CustomerOrdersResponse;
import com.gabriaum.btgpactual.adapter.in.web.generated.model.TotalOrders;
import com.gabriaum.btgpactual.api.adapter.in.mapper.SwaggerMapper;
import com.gabriaum.btgpactual.api.application.port.in.OrderServicePort;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrderController implements OrdersApi {
    private final OrderServicePort service;
    private final SwaggerMapper swaggerMapper;

    @Override
    public ResponseEntity<TotalOrders> getCustomerTotalOrders(String customerId) {
        var totalOrders = service.getTotalOrders(customerId);
        var response = swaggerMapper.toTotalOrders(totalOrders);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<CustomerOrdersResponse> getCustomerOrders(String customerId, Integer page, Integer size) {
        CustomerOrders customerOrders = page == null || size == null || page < 0 || size <= 0 ?
                service.getCustomerOrders(customerId) :
                service.getCustomerOrders(customerId, page, size);

        var response = swaggerMapper.toCustomerOrderResponse(customerOrders);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<TotalOrders> getTotalOrders() {
        var totalOrders = service.getTotalOrders();
        var response = swaggerMapper.toTotalOrders(totalOrders);
        return ResponseEntity.ok(response);
    }
}