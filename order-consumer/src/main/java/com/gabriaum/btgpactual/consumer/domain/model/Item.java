package com.gabriaum.btgpactual.consumer.domain.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Item {
    private String produto;
    private Integer quantidade;
    private BigDecimal preco;
}