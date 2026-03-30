package com.finance_intelligence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "stock_snapshots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockSnapshot {

    @Id
    @Column(name = "asset_id")
    private UUID assetId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "asset_id")
    private Asset asset;

    // Nguồn dữ liệu (VNDirect, SSI...)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_id")
    private DataSource dataSource;

    // Thời điểm snapshot được lấy
    @Column(name = "snapshot_time", nullable = false)
    private OffsetDateTime snapshotTime;

    // Giá cuối cùng khớp lệnh
    @Column(name = "last_price", nullable = false, precision = 18, scale = 6)
    private BigDecimal lastPrice;

    // +/- so với phiên trước (VD: +1200)
    @Column(name = "change_amount", precision = 18, scale = 6)
    private BigDecimal changeAmount;

    // % thay đổi (VD: +1.35)
    @Column(name = "change_percent", precision = 10, scale = 4)
    private BigDecimal changePercent;

    @Column(name = "open_price", precision = 18, scale = 6)
    private BigDecimal openPrice;

    @Column(name = "high_price", precision = 18, scale = 6)
    private BigDecimal highPrice;

    @Column(name = "low_price", precision = 18, scale = 6)
    private BigDecimal lowPrice;

    @Column(name = "previous_close", precision = 18, scale = 6)
    private BigDecimal previousClose;

    // Khối lượng khớp lệnh
    @Column(name = "volume")
    private Long volume;

    // Giá trị khớp lệnh (VND)
    @Column(name = "value_traded", precision = 24, scale = 2)
    private BigDecimal valueTraded;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}