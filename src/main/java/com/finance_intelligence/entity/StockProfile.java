package com.finance_intelligence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "stock_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockProfile {

    @Id
    @Column(name = "asset_id")
    private UUID assetId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "asset_id")
    private Asset asset;

    @Column(name = "company_name", nullable = false, length = 300)
    private String companyName;

    @Column(name = "short_name", length = 150)
    private String shortName;

    // Ví dụ: "Banking", "Technology"
    @Column(name = "industry", length = 100)
    private String industry;

    // Ví dụ: "Financials", "Information Technology"
    @Column(name = "sector", length = 100)
    private String sector;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "website_url")
    private String websiteUrl;

    @Column(name = "listed_date")
    private LocalDate listedDate;

    // Số lượng cổ phiếu 1 lô (VN thường = 100)
    @Column(name = "lot_size")
    private Integer lotSize;

    // Bước giá tối thiểu (VN = 10 VND)
    @Column(name = "price_step", precision = 18, scale = 6)
    private BigDecimal priceStep;

    @Column(name = "isin", length = 32)
    private String isin;

    @Column(name = "market_cap", precision = 24, scale = 2)
    private BigDecimal marketCap;

    @Column(name = "shares_outstanding", precision = 24, scale = 2)
    private BigDecimal sharesOutstanding;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}