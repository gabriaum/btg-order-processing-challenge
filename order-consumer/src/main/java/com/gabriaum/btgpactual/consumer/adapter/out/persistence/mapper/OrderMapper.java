package com.gabriaum.btgpactual.consumer.adapter.out.persistence.mapper;

import com.gabriaum.btgpactual.consumer.adapter.out.persistence.OrderEntity;
import com.gabriaum.btgpactual.consumer.domain.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
    public OrderEntity toOrderEntity(Order order) {
        OrderEntity entity = new OrderEntity();
        entity.setOrderId(order.getCodigoPedido());
        entity.setCustomerId(order.getCodigoCliente());
        return entity;
    }

    public Order toOrder(OrderEntity entity) {
        Order order = new Order();
        order.setId(entity.getId());
        order.setCodigoPedido(entity.getOrderId());
        order.setCodigoCliente(entity.getCustomerId());
        return order;
    }
}
