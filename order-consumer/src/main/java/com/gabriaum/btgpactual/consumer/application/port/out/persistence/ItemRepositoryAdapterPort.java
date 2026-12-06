package com.gabriaum.btgpactual.consumer.application.port.out.persistence;

import com.gabriaum.btgpactual.consumer.domain.model.Item;

import java.util.List;

public interface ItemRepositoryAdapterPort {
    List<Item> saveAll(String orderId, Iterable<Item> items);
    Item save(Item item);
}
