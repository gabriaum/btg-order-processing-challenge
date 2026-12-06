package com.gabriaum.btgpactual.api.domain.model;

import java.math.BigDecimal;

public record Item(
        String product,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
) {}