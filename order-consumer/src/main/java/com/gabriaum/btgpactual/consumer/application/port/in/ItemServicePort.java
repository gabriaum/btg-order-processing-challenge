package com.gabriaum.btgpactual.consumer.application.port.in;

import com.gabriaum.btgpactual.consumer.domain.model.Item;

import java.util.List;

public interface ItemServicePort {
    List<Item> process(String orderId, List<Item> item);
    Item process(Item item);
}