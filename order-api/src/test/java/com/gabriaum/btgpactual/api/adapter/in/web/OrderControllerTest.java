package com.gabriaum.btgpactual.api.adapter.in.web;

import com.gabriaum.btgpactual.adapter.in.web.generated.model.CustomerOrdersResponse;
import com.gabriaum.btgpactual.api.adapter.in.mapper.SwaggerMapper;
import com.gabriaum.btgpactual.api.application.port.in.OrderServicePort;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {
    @Mock
    private OrderServicePort service;

    @Mock
    private SwaggerMapper swaggerMapper;

    private OrderController controller;

    @BeforeEach
    void setUp() {
        controller = new OrderController(service, swaggerMapper);
    }

    @Test
    void shouldReturnBadRequestForInvalidPagination() {
        var ex = assertThrows(ResponseStatusException.class,
                () -> controller.getCustomerOrders("cust-1", -1, 10));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
    }

    @Test
    void shouldCallUnpagedServiceWhenPaginationIsMissing() {
        var customerOrders = new CustomerOrders("cust-1", 1L, List.of());
        when(service.getCustomerOrders("cust-1")).thenReturn(customerOrders);
        when(swaggerMapper.toCustomerOrderResponse(customerOrders)).thenReturn(new CustomerOrdersResponse());

        controller.getCustomerOrders("cust-1", null, null);

        verify(service).getCustomerOrders("cust-1");
    }
}

