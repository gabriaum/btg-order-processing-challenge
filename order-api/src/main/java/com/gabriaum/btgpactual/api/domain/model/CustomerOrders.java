package com.gabriaum.btgpactual.api.domain.model;

import java.util.List;

public record CustomerOrders(
        String customerId,
        Long totalOrders,
        List<Order> orders
) {}