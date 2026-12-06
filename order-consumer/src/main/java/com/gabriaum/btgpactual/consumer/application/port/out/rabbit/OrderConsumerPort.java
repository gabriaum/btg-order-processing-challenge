package com.gabriaum.btgpactual.consumer.application.port.out.rabbit;

import com.gabriaum.btgpactual.consumer.domain.model.Order;

public interface OrderConsumerPort {
    void consume(Order order);
}