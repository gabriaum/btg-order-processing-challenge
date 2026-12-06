package com.gabriaum.btgpactual.api.domain.model;

import java.math.BigDecimal;

public record Item(
        String produto,
        Integer quantidade,
        BigDecimal preco
) {}