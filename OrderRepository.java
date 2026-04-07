package com.trading.platform.repository;

import com.trading.platform.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderRefNumber(String orderRefNumber);

    Page<Order> findBySymbol(String symbol, Pageable pageable);
    Page<Order> findByStatus(Order.OrderStatus status, Pageable pageable);
    Page<Order> findByClientId(String clientId, Pageable pageable);
    Page<Order> findBySymbolAndStatus(String symbol, Order.OrderStatus status, Pageable pageable);

    @Query("SELECT o FROM Order o WHERE " +
           "(:symbol IS NULL OR o.symbol = :symbol) AND " +
           "(:status IS NULL OR o.status = :status) AND " +
           "(:clientId IS NULL OR o.clientId = :clientId) AND " +
           "(:side IS NULL OR o.side = :side) AND " +
           "(:orderType IS NULL OR o.orderType = :orderType) AND " +
           "(:from IS NULL OR o.createdAt >= :from) AND " +
           "(:to IS NULL OR o.createdAt <= :to)")
    Page<Order> findWithFilters(
            @Param("symbol") String symbol,
            @Param("status") Order.OrderStatus status,
            @Param("clientId") String clientId,
            @Param("side") Order.OrderSide side,
            @Param("orderType") Order.OrderType orderType,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to,
            Pageable pageable);

    List<Order> findTop10ByOrderByCreatedAtDesc();

    long countByStatus(Order.OrderStatus status);

    @Query("SELECT o.status, COUNT(o) FROM Order o GROUP BY o.status")
    List<Object[]> countByStatusGrouped();
}
