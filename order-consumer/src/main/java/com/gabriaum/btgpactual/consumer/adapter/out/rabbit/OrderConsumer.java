package com.gabriaum.btgpactual.consumer.adapter.out.rabbit;

import com.gabriaum.btgpactual.consumer.application.port.in.ItemServicePort;
import com.gabriaum.btgpactual.consumer.application.port.in.OrderServicePort;
import com.gabriaum.btgpactual.consumer.application.port.out.rabbit.OrderConsumerPort;
import com.gabriaum.btgpactual.consumer.domain.exception.OrderAlreadyExistsException;
import com.gabriaum.btgpactual.consumer.domain.model.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderConsumer implements OrderConsumerPort {
    private final OrderServicePort orderService;
    private final ItemServicePort itemServicePort;

    @Override
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consume(Order order) {
        log.info(Strings.repeat("-", 50));
        log.info("Received order: {}", order);

        try {
            var savedOrder = orderService.process(order);
            itemServicePort.process(savedOrder.getCodigoPedido(), order.getItens());
        } catch (OrderAlreadyExistsException ex) {
            log.warn("Skipping duplicated order ID {}", order.getCodigoPedido());
        }

        log.info(Strings.repeat("-", 50));
    }
}