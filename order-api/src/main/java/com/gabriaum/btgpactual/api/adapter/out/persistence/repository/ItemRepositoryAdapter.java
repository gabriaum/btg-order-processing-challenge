package com.gabriaum.btgpactual.api.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.api.adapter.out.persistence.mapper.ItemMapper;
import com.gabriaum.btgpactual.api.adapter.out.persistence.repository.ItemRepository;
import com.gabriaum.btgpactual.api.adapter.out.persistence.repository.OrderRepository;
import com.gabriaum.btgpactual.api.application.port.out.persistence.ItemRepositoryAdapterPort;
import com.gabriaum.btgpactual.api.domain.model.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ItemRepositoryAdapter implements ItemRepositoryAdapterPort {
    private final ItemRepository repository;
    private final OrderRepository orderRepository;
    private final ItemMapper itemMapper;

    @Override
    public List<Item> saveAll(String orderId, Iterable<Item> items) {
        var itemEntities = itemMapper.toEntityList(items);
        if (itemEntities.isEmpty())
            return new ArrayList<>();

        var order = orderRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        itemEntities.forEach(item -> item.setOrder(order));
        var savedEntities = repository.saveAll(itemEntities);
        return savedEntities
                .stream()
                .map(itemMapper::toItem)
                .toList();
    }

    @Override
    public Item save(Item item) {
        var itemEntity = itemMapper.toItemEntity(item);
        var order = orderRepository.findById(itemEntity.getOrder().getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        itemEntity.setOrder(order);
        var savedEntity = repository.save(itemEntity);
        return itemMapper.toItem(savedEntity);
    }
}