package com.gabriaum.btgpactual.api.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.api.adapter.out.persistence.OrderEntity;
import com.gabriaum.btgpactual.api.adapter.out.persistence.mapper.OrderMapper;
import com.gabriaum.btgpactual.api.domain.exception.CustomerNotFoundException;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderRepositoryAdapterTest {
    @Mock
    private OrderRepository repository;

    @Mock
    private OrderMapper orderMapper;

    private OrderRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new OrderRepositoryAdapter(repository, orderMapper);
    }

    @Test
    void shouldUseCustomerTotalCountForPaginatedResponse() {
        var entities = List.of(new OrderEntity());
        var expected = new CustomerOrders("cust-1", 10L, List.of());

        when(repository.countByCustomerId("cust-1")).thenReturn(10L);
        when(repository.findAllByCustomerIdOrderByCreatedAtDesc("cust-1", PageRequest.of(0, 1))).thenReturn(entities);
        when(orderMapper.toCustomerOrders("cust-1", 10L, entities)).thenReturn(expected);

        var result = adapter.getCustomerOrders("cust-1", 0, 1);

        assertSame(expected, result);
        verify(orderMapper).toCustomerOrders("cust-1", 10L, entities);
    }

    @Test
    void shouldThrowWhenCustomerDoesNotExistInPaginatedQuery() {
        when(repository.countByCustomerId("cust-1")).thenReturn(0L);

        assertThrows(CustomerNotFoundException.class, () -> adapter.getCustomerOrders("cust-1", 0, 10));
    }
}