package com.gabriaum.btgpactual.consumer.application.service;

import com.gabriaum.btgpactual.consumer.application.port.in.OrderServicePort;
import com.gabriaum.btgpactual.consumer.application.port.out.persistence.OrderRepositoryAdapterPort;
import com.gabriaum.btgpactual.consumer.domain.exception.OrderAlreadyExistsException;
import com.gabriaum.btgpactual.consumer.domain.model.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService implements OrderServicePort {
    private final OrderRepositoryAdapterPort repositoryAdapter;

    @Override
    @Transactional
    public Order process(Order order) {
        log.info("Starting verification of the order ID to be registered: {}", order.getCodigoPedido());
        if (repositoryAdapter.existsByOrderId(order.getCodigoPedido())) {
            log.error("order ID already registered: {}", order.getCodigoPedido());
            throw new OrderAlreadyExistsException(order.getCodigoPedido());
        }

        log.info("Order ID not registered, proceeding to save the order: {}", order.getCodigoPedido());
        try {
            order = repositoryAdapter.save(order);
        } catch (DataIntegrityViolationException ex) {
            throw new OrderAlreadyExistsException(order.getCodigoPedido());
        }

        log.info("Order saved successfully: {}", order.getCodigoPedido());
        return order;
    }
}