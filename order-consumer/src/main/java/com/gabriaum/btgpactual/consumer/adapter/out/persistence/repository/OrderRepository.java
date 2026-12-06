package com.gabriaum.btgpactual.consumer.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.consumer.adapter.out.persistence.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    Boolean existsByOrderId(String orderId);
}
