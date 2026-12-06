package com.gabriaum.btgpactual.api.application.port.out.persistence;

import com.gabriaum.btgpactual.api.domain.model.Item;

import java.util.List;

public interface ItemRepositoryAdapterPort {
    List<Item> saveAll(String orderId, Iterable<Item> items);
    Item save(Item item);
}
