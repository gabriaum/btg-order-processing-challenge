package com.gabriaum.btgpactual.consumer.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.consumer.adapter.out.persistence.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {
}