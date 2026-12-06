package com.gabriaum.btgpactual.consumer.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.consumer.adapter.out.persistence.mapper.OrderMapper;
import com.gabriaum.btgpactual.consumer.application.port.out.persistence.OrderRepositoryAdapterPort;
import com.gabriaum.btgpactual.consumer.domain.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepositoryAdapterPort {
    private final OrderRepository repository;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public Order save(Order order) {
        var orderEntity = orderMapper.toOrderEntity(order);
        var savedOrderEntity = repository.save(orderEntity);
        return orderMapper.toOrder(savedOrderEntity);
    }

    @Override
    public Boolean existsByOrderId(String orderId) {
        return repository.existsByOrderId(orderId);
    }
}