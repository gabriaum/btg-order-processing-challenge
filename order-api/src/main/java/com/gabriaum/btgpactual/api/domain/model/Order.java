package com.gabriaum.btgpactual.api.domain.model;

import java.time.LocalDateTime;
import java.util.List;

public record Order(
        Long id,
        String orderId,
        String customerId,
        LocalDateTime createdAt,
        List<Item> items
) {}