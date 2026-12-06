package com.gabriaum.btgpactual.api.application.port.out.persistence;

import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import com.gabriaum.btgpactual.api.domain.model.Order;
import com.gabriaum.btgpactual.api.domain.model.TotalOrders;

public interface OrderRepositoryAdapterPort {
    CustomerOrders getCustomerOrders(String customerId);
    CustomerOrders getCustomerOrders(String customerId, Integer page, Integer size);
    Order getOrder(String orderId);
    TotalOrders getTotalOrders(String customerId);
    TotalOrders getTotalOrders();
}