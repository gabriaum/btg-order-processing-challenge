package com.gabriaum.btgpactual.consumer.adapter.out.persistence.mapper;

import com.gabriaum.btgpactual.consumer.adapter.out.persistence.ItemEntity;
import com.gabriaum.btgpactual.consumer.domain.model.Item;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class ItemMapper {
    public ItemEntity toItemEntity(Item item) {
        ItemEntity entity = new ItemEntity();
        entity.setName(item.getProduto());
        entity.setQuantity(item.getQuantidade());
        entity.setUnitPrice(item.getPreco());
        entity.setTotalPrice(item.getPreco().multiply(new BigDecimal(item.getQuantidade())));
        return entity;
    }

    public List<ItemEntity> toEntityList(Iterable<Item> items) {
        List<ItemEntity> entities = new ArrayList<>();
        for (Item item : items)
            entities.add(toItemEntity(item));

        return entities;
    }

    public Item toItem(ItemEntity entity) {
        Item item = new Item();
        item.setProduto(entity.getName());
        item.setQuantidade(entity.getQuantity());
        item.setPreco(entity.getUnitPrice());
        return item;
    }
}