package com.trading.platform.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs", indexes = {
    @Index(name = "idx_audit_order_ref", columnList = "orderRefNumber"),
    @Index(name = "idx_audit_timestamp", columnList = "timestamp")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderRefNumber;
    private String eventType;    // ORDER_CREATED, ORDER_CANCELLED, CANCEL_REQUESTED, STATUS_CHANGED
    private String previousStatus;
    private String newStatus;

    @Column(columnDefinition = "TEXT")
    private String details;

    private String initiatedBy;  // system, user, fix-gateway

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @PrePersist
    protected void onCreate() {
        if (timestamp == null) timestamp = LocalDateTime.now();
    }
}
