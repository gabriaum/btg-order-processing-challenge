package com.gabriaum.btgpactual.consumer.application.port.in;

import com.gabriaum.btgpactual.consumer.domain.model.Item;

import java.util.List;

public interface ItemServicePort {
    List<Item> process(List<Item> item);
    Item process(Item item);
}