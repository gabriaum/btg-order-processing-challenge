package com.gabriaum.btgpactual.api.adapter.out.persistence;

import com.gabriaum.btgpactual.api.adapter.out.persistence.OrderEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Table(name = "TB_ITMS")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(name = "itm_id", nullable = false)
    private String name;

    @Min(1)
    private Integer quantity;

    @Column(name = "unit_prc", nullable = false)
    private BigDecimal unitPrice;

    @Column(name = "ttl_prc", nullable = false)
    private BigDecimal totalPrice;

    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL)
    private OrderEntity order;

    @PrePersist
    public void prePersist() {
        if (this.quantity == null)
            this.quantity = 1;
    }
}