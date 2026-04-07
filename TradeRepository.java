package com.trading.platform.repository;

import com.trading.platform.entity.Trade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TradeRepository extends JpaRepository<Trade, Long> {

    Optional<Trade> findByTradeRefNumber(String tradeRefNumber);

    Page<Trade> findBySymbol(String symbol, Pageable pageable);
    Page<Trade> findBySymbolOrderByExecutedAtDesc(String symbol, Pageable pageable);

    @Query("SELECT t FROM Trade t WHERE " +
           "(:symbol IS NULL OR t.symbol = :symbol) AND " +
           "(:from IS NULL OR t.executedAt >= :from) AND " +
           "(:to IS NULL OR t.executedAt <= :to)")
    Page<Trade> findWithFilters(
            @Param("symbol") String symbol,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to,
            Pageable pageable);

    @Query("SELECT t.symbol, SUM(t.quantity), SUM(t.notionalValue), COUNT(t) " +
           "FROM Trade t WHERE (:from IS NULL OR t.executedAt >= :from) " +
           "GROUP BY t.symbol")
    List<Object[]> tradeStatsBySymbol(@Param("from") LocalDateTime from);

    List<Trade> findTop10BySymbolOrderByExecutedAtDesc(String symbol);
    List<Trade> findTop10ByOrderByExecutedAtDesc();
}
