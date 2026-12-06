package com.gabriaum.btgpactual.api.adapter.out.persistence.mapper;

import com.gabriaum.btgpactual.api.adapter.out.persistence.OrderEntity;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import com.gabriaum.btgpactual.api.domain.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderMapper {
    private final ItemMapper itemMapper;

    public OrderEntity toOrderEntity(Order order) {
        OrderEntity entity = new OrderEntity();
        entity.setOrderId(order.orderId());
        entity.setCustomerId(order.customerId());
        return entity;
    }

    public Order toOrder(OrderEntity entity) {
        return new Order(
                entity.getId(),
                entity.getOrderId(),
                entity.getCustomerId(),
                entity.getCreatedAt(),
                entity.getItems()
                        .stream()
                        .map(itemMapper::toItem)
                        .toList()
        );
    }

    public CustomerOrders toCustomerOrders(String customerId, List<OrderEntity> entities) {
        return toCustomerOrders(customerId, (long) entities.size(), entities);
    }

    public CustomerOrders toCustomerOrders(String customerId, Long totalOrders, List<OrderEntity> entities) {
        return new CustomerOrders(
                customerId,
                totalOrders,
                entities.stream()
                        .map(this::toOrder)
                        .toList()
        );
    }
}