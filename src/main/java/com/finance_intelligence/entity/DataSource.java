package com.finance_intelligence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "data_sources")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataSource {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    // Ví dụ: "VNDirect API", "SSI FastConnect", "CafeF Scraper"
    @Column(name = "source_name", nullable = false, unique = true, length = 100)
    private String sourceName;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false, length = 50)
    private SourceType sourceType;

    @Column(name = "base_url")
    private String baseUrl;

    // Tên biến môi trường chứa API key (không lưu key thật vào DB)
    @Column(name = "api_key_name", length = 100)
    private String apiKeyName;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Column(name = "rate_limit_per_minute")
    private Integer rateLimitPerMinute;

    @Column(name = "last_sync_at")
    private OffsetDateTime lastSyncAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    public enum SourceType {
        api, broker_api, scraper, manual
    }
}