package com.finance_intelligence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "asset_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetMetadata {

    @Id
    @Column(name = "asset_id")
    private UUID assetId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "asset_id")
    private Asset asset;

    // Lưu dữ liệu linh hoạt từ API ngoài dưới dạng JSON string
    // Ví dụ: { "foreign_room": 15000000, "industry_code": "B1" }
    @Column(name = "extra_data", columnDefinition = "jsonb")
    private String extraData = "{}";

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}