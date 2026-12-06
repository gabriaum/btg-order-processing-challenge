package com.gabriaum.btgpactual.api.application.service;

import com.gabriaum.btgpactual.api.application.port.in.OrderServicePort;
import com.gabriaum.btgpactual.api.application.port.out.persistence.OrderRepositoryAdapterPort;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import com.gabriaum.btgpactual.api.domain.model.TotalOrders;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService implements OrderServicePort {
    private final OrderRepositoryAdapterPort repository;

    @Override
    public CustomerOrders getCustomerOrders(String customerId) {
        return repository.getCustomerOrders(customerId);
    }

    @Override
    public CustomerOrders getCustomerOrders(String customerId, Integer page, Integer size) {
        return repository.getCustomerOrders(customerId, page, size);
    }

    @Override
    public TotalOrders getTotalOrders(String customerId) {
        return repository.getTotalOrders(customerId);
    }

    @Override
    public TotalOrders getTotalOrders() {
        return repository.getTotalOrders();
    }
}