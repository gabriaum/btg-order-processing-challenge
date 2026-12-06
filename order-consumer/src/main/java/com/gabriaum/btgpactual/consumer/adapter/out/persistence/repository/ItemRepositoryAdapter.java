package com.gabriaum.btgpactual.consumer.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.consumer.adapter.out.persistence.mapper.ItemMapper;
import com.gabriaum.btgpactual.consumer.application.port.out.persistence.ItemRepositoryAdapterPort;
import com.gabriaum.btgpactual.consumer.domain.model.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ItemRepositoryAdapter implements ItemRepositoryAdapterPort {
    private final ItemRepository repository;
    private final ItemMapper itemMapper;

    @Override
    public List<Item> saveAll(Iterable<Item> items) {
        var itemEntities = itemMapper.toEntityList(items);
        var savedEntities = repository.saveAll(itemEntities);
        return savedEntities
                .stream()
                .map(itemMapper::toItem)
                .toList();
    }

    @Override
    public Item save(Item item) {
        return null;
    }
}
