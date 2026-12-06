package com.gabriaum.btgpactual.api.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.api.adapter.out.persistence.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {
    List<ItemEntity> findAllByOrderId(Long orderId);
}