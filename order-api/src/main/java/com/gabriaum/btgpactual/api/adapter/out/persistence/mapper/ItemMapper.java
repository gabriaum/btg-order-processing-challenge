package com.gabriaum.btgpactual.api.adapter.out.persistence.mapper;

import com.gabriaum.btgpactual.api.adapter.out.persistence.ItemEntity;
import com.gabriaum.btgpactual.api.domain.model.Item;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class ItemMapper {
    public ItemEntity toItemEntity(Item item) {
        ItemEntity entity = new ItemEntity();
        entity.setName(item.product());
        entity.setQuantity(item.quantity());
        entity.setUnitPrice(item.unitPrice());
        entity.setTotalPrice(item.totalPrice());
        return entity;
    }

    public List<ItemEntity> toEntityList(Iterable<Item> items) {
        List<ItemEntity> entities = new ArrayList<>();
        for (Item item : items)
            entities.add(toItemEntity(item));

        return entities;
    }

    public Item toItem(ItemEntity entity) {
        return new Item(
                entity.getName(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                entity.getTotalPrice()
        );
    }
}