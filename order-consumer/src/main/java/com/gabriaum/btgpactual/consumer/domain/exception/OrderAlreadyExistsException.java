package com.gabriaum.btgpactual.consumer.domain.exception;

public class OrderAlreadyExistsException extends RuntimeException {
    public OrderAlreadyExistsException(String orderId) {
        super(String.format("Order with ID %s already exists.", orderId));
    }
}