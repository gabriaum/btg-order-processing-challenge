package com.gabriaum.btgpactual.consumer.application.service;

import com.gabriaum.btgpactual.consumer.application.port.in.ItemServicePort;
import com.gabriaum.btgpactual.consumer.application.port.out.persistence.ItemRepositoryAdapterPort;
import com.gabriaum.btgpactual.consumer.domain.model.Item;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemService implements ItemServicePort {
    private final ItemRepositoryAdapterPort repository;

    @Override
    @Transactional
    public List<Item> process(String orderId, List<Item> item) {
        log.info("Processing items: {}", item);
        List<Item> entities = repository.saveAll(orderId, item);
        log.info("Saved entities: {}", entities);
        return entities;
    }

    @Override
    public Item process(Item item) {
        log.info("Processing item: {}", item);
        Item entity = repository.save(item);
        log.info("Saved entity: {}", entity);
        return entity;
    }
}