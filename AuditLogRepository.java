package com.trading.platform.repository;

import com.trading.platform.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByOrderRefNumberOrderByTimestampAsc(String orderRefNumber);
    List<AuditLog> findTop50ByOrderByTimestampDesc();
}
