package com.gabriaum.btgpactual.consumer.domain.model;

import lombok.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Order {
    private Long id;

    @NotBlank
    private String codigoPedido;

    @NotBlank
    private String codigoCliente;

    @NotEmpty
    private List<@Valid Item> itens;
}