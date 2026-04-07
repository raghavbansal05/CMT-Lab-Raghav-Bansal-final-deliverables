package com.trading.platform.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "trades", indexes = {
    @Index(name = "idx_trade_symbol", columnList = "symbol"),
    @Index(name = "idx_trade_created", columnList = "executedAt"),
    @Index(name = "idx_trade_buyer", columnList = "buyOrderRef"),
    @Index(name = "idx_trade_seller", columnList = "sellOrderRef")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String tradeRefNumber;

    @Column(nullable = false)
    private String symbol;

    private String buyOrderRef;
    private String sellOrderRef;

    @Column(nullable = false)
    private BigDecimal quantity;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private BigDecimal notionalValue;

    private String buyClientId;
    private String sellClientId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime executedAt;

    @PrePersist
    protected void onCreate() {
        executedAt = LocalDateTime.now();
        if (notionalValue == null && quantity != null && price != null) {
            notionalValue = quantity.multiply(price);
        }
    }
}
