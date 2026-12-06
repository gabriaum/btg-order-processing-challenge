package com.gabriaum.btgpactual.api.adapter.in.mapper;

import com.gabriaum.btgpactual.adapter.in.web.generated.model.CustomerOrdersResponse;
import com.gabriaum.btgpactual.adapter.in.web.generated.model.OrderItemResponse;
import com.gabriaum.btgpactual.adapter.in.web.generated.model.OrderResponse;
import com.gabriaum.btgpactual.adapter.in.web.generated.model.TotalOrders;
import com.gabriaum.btgpactual.api.domain.model.CustomerOrders;
import com.gabriaum.btgpactual.api.domain.model.Item;
import com.gabriaum.btgpactual.api.domain.model.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.ZoneOffset;

@Component
public class SwaggerMapper {
    public CustomerOrdersResponse toCustomerOrderResponse(CustomerOrders customerOrders) {
        CustomerOrdersResponse response = new CustomerOrdersResponse();
        response.setCodigoCliente(customerOrders.customerId());
        response.setTotalPedidos(customerOrders.totalOrders());
        response.setPedidos(customerOrders.orders().stream().map(this::toOrderResponse).toList());
        return response;
    }

    public TotalOrders toTotalOrders(com.gabriaum.btgpactual.api.domain.model.TotalOrders totalOrders) {
        TotalOrders total = new TotalOrders();
        total.setTotalPedidos(totalOrders.totalOrders());
        total.setValorTotal(totalOrders.totalPrice());
        return total;
    }

    public OrderResponse toOrderResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setCodigoPedido(order.orderId());
        response.setDataRecebimento(order.createdAt().atOffset(ZoneOffset.UTC));
        response.setItens(order.items().stream().map(this::toOrderItemResponse).toList());
        response.setValorTotal(order.items().stream().map(Item::totalPrice).reduce(BigDecimal.ZERO, BigDecimal::add));
        return response;
    }

    public OrderItemResponse toOrderItemResponse(Item item) {
        OrderItemResponse response = new OrderItemResponse();
        response.setProduto(item.product());
        response.setQuantidade(item.quantity());
        response.setValorTotal(item.totalPrice());
        response.setValorUnitario(item.unitPrice());
        return response;
    }
}
