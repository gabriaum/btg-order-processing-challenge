package com.gabriaum.btgpactual.api.domain.model;

import java.util.List;

public record Order(
        Long id,
        String codigoPedido,
        String codigoCliente,
        List<Item> itens
) {}