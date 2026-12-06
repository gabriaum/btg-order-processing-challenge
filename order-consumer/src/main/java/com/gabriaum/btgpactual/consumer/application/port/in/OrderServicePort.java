package com.gabriaum.btgpactual.consumer.application.port.in;

import com.gabriaum.btgpactual.consumer.domain.model.Order;

public interface OrderServicePort {
    Order process(Order order);
}