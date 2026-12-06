package com.gabriaum.btgpactual.consumer.application.service;

import com.gabriaum.btgpactual.consumer.application.port.out.persistence.OrderRepositoryAdapterPort;
import com.gabriaum.btgpactual.consumer.domain.exception.OrderAlreadyExistsException;
import com.gabriaum.btgpactual.consumer.domain.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    private OrderRepositoryAdapterPort repositoryAdapter;

    @InjectMocks
    private OrderService service;

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
        order.setCodigoPedido("123");
        order.setCodigoCliente("ABC");
    }

    @Test
    void shouldThrowWhenOrderAlreadyExists() {
        when(repositoryAdapter.existsByOrderId("123")).thenReturn(true);
        assertThrows(OrderAlreadyExistsException.class, () -> service.process(order));
    }

    @Test
    void shouldTranslateUniqueConstraintViolationToDomainException() {
        when(repositoryAdapter.existsByOrderId("123")).thenReturn(false);
        when(repositoryAdapter.save(order)).thenThrow(new DataIntegrityViolationException("unique"));
        assertThrows(OrderAlreadyExistsException.class, () -> service.process(order));
    }

    @Test
    void shouldPersistOrderWhenOrderIsNew() {
        when(repositoryAdapter.existsByOrderId("123")).thenReturn(false);
        when(repositoryAdapter.save(order)).thenReturn(order);

        var saved = service.process(order);

        assertSame(order, saved);
        verify(repositoryAdapter).save(order);
    }
}