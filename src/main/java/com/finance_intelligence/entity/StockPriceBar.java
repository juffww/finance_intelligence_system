package com.finance_intelligence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

// ----------------------------------------------------------------
// Composite PK: (asset_id, timeframe, bar_time)
// ----------------------------------------------------------------

@Entity
@Table(name = "stock_price_bars")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockPriceBar {

    @EmbeddedId
    private StockPriceBarId id;

    // asset_id nằm trong composite key nhưng cần relation tới Asset
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("assetId")            // "assetId" phải trùng với tên field trong StockPriceBarId
    @JoinColumn(name = "asset_id")
    private Asset asset;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_id")
    private DataSource dataSource;

    @Column(name = "open_price", nullable = false, precision = 18, scale = 6)
    private BigDecimal openPrice;

    @Column(name = "high_price", nullable = false, precision = 18, scale = 6)
    private BigDecimal highPrice;

    @Column(name = "low_price", nullable = false, precision = 18, scale = 6)
    private BigDecimal lowPrice;

    @Column(name = "close_price", nullable = false, precision = 18, scale = 6)
    private BigDecimal closePrice;

    @Column(name = "volume")
    private Long volume;

    @Column(name = "value_traded", precision = 24, scale = 2)
    private BigDecimal valueTraded;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    // ----------------------------------------------------------------
    // Composite Primary Key class
    // ----------------------------------------------------------------
    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @EqualsAndHashCode
    public static class StockPriceBarId implements java.io.Serializable {

        @Column(name = "asset_id")
        private UUID assetId;

        // Khung thời gian: "1m","5m","15m","30m","1h","4h","1d","1w","1mo"
        @Column(name = "timeframe", length = 20)
        private String timeframe;

        // Thời điểm mở đầu của cây nến
        @Column(name = "bar_time")
        private OffsetDateTime barTime;
    }

    // Enum tiện lợi để dùng trong code thay vì nhập chuỗi tay
    public enum Timeframe {
        m1("1m"), m5("5m"), m15("15m"), m30("30m"),
        h1("1h"), h4("4h"), d1("1d"), w1("1w"), mo1("1mo");

        private final String value;
        Timeframe(String value) { this.value = value; }
        public String getValue() { return value; }
    }
}