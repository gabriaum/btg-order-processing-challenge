package com.gabriaum.btgpactual.api.application.port.in;

import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import com.gabriaum.btgpactual.api.domain.model.TotalOrders;

public interface OrderServicePort {
    CustomerOrders getCustomerOrders(String customerId);
    CustomerOrders getCustomerOrders(String customerId, Integer page, Integer size);
    TotalOrders getTotalOrders(String customerId);
    TotalOrders getTotalOrders();
}