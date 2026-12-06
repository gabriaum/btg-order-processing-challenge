package com.gabriaum.btgpactual.consumer.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private String codigoPedido;
    private String codigoCliente;
    private List<Item> itens;
}