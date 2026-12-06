package com.gabriaum.btgpactual.api.domain.model;

import java.math.BigDecimal;

public record TotalOrders(
        Long totalOrders,
        BigDecimal totalPrice
) {}