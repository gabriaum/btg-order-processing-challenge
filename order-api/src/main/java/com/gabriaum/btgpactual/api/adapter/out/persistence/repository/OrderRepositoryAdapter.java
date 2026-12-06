package com.gabriaum.btgpactual.api.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.api.adapter.out.persistence.mapper.OrderMapper;
import com.gabriaum.btgpactual.api.application.port.out.persistence.OrderRepositoryAdapterPort;
import com.gabriaum.btgpactual.api.domain.exception.CustomerNotFoundException;
import com.gabriaum.btgpactual.api.domain.exception.OrderNotFoundException;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import com.gabriaum.btgpactual.api.domain.model.Order;
import com.gabriaum.btgpactual.api.domain.model.TotalOrders;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderRepositoryAdapter implements OrderRepositoryAdapterPort {
    private final OrderRepository repository;
    private final OrderMapper orderMapper;

    @Override
    public CustomerOrders getCustomerOrders(String customerId) {
        var orders = repository.findAllByCustomerId(customerId);
        if (orders.isEmpty())
            throw new CustomerNotFoundException(customerId);

        return orderMapper.toCustomerOrders(customerId, orders);
    }

    @Override
    public CustomerOrders getCustomerOrders(String customerId, Integer page, Integer size) {
        var totalOrders = repository.countByCustomerId(customerId);
        if (totalOrders == 0)
            throw new CustomerNotFoundException(customerId);

        var orders = repository.findAllByCustomerIdOrderByCreatedAtDesc(customerId, PageRequest.of(page, size));
        return orderMapper.toCustomerOrders(customerId, totalOrders, orders);
    }

    @Override
    public Order getOrder(String orderId) {
        return repository.findByOrderId(orderId)
                .map(orderMapper::toOrder)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    @Override
    public TotalOrders getTotalOrders(String customerId) {
        var totalOrders = repository.countByCustomerId(customerId);
        if (totalOrders == 0)
            throw new CustomerNotFoundException(customerId);

        var totalPrice = repository.sumTotalPriceByCustomerId(customerId);
        return new TotalOrders(totalOrders, totalPrice);
    }

    @Override
    public TotalOrders getTotalOrders() {
        return new TotalOrders(repository.count(), repository.sumTotalPrice());
    }
}