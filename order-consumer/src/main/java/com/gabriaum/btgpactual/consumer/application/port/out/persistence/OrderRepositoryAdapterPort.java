package com.gabriaum.btgpactual.consumer.application.port.out.persistence;

import com.gabriaum.btgpactual.consumer.domain.model.Order;

public interface OrderRepositoryAdapterPort {
    Order save(Order order);
    Boolean existsByOrderId(String orderId);
}