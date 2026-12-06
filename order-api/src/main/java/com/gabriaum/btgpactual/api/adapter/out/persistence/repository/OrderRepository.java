package com.gabriaum.btgpactual.api.adapter.out.persistence.repository;

import com.gabriaum.btgpactual.api.adapter.out.persistence.OrderEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    @EntityGraph(attributePaths = "items")
    Optional<OrderEntity> findByOrderId(String orderId);

    @EntityGraph(attributePaths = "items")
    List<OrderEntity> findAllByCustomerId(String customerId);

    @EntityGraph(attributePaths = "items")
    List<OrderEntity> findAllByCustomerIdOrderByCreatedAtDesc(String customerId, Pageable pageable);

    Long countByCustomerId(String customerId);

    @Query("""
            SELECT COALESCE(SUM(i.totalPrice), 0)
            FROM OrderEntity o
            JOIN o.items i
            """)
    BigDecimal sumTotalPrice();

    @Query("""
            SELECT COALESCE(SUM(i.totalPrice), 0)
            FROM OrderEntity o
            JOIN o.items i
            WHERE o.customerId = :customerId
            """)
    BigDecimal sumTotalPriceByCustomerId(@Param("customerId") String customerId);
}