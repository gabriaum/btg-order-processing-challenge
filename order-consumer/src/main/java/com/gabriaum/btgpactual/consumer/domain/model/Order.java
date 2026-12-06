package com.gabriaum.btgpactual.consumer.domain.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Order {
    private Long id;
    private String codigoPedido;
    private String codigoCliente;
    private List<Item> itens;
}