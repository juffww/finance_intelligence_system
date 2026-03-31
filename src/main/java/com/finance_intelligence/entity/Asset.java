package com.finance_intelligence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "assets",
        uniqueConstraints = @UniqueConstraint(
                name = "up_assets_symbol_exchange",
                columnNames = {"symbol", "excahnge"}
        )
)
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "symbol", nullable = false, length = 20)
    private String symbol;

    @Column(name = "name", nullable = false, length = 300)
    private String name;

    // Nhiều asset có thể chung 1 type
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_type", nullable = false)
    private AssetType assetType;

    // Ví dụ: "HOSE", "HNX", "UPCOM"
    @Column(name = "exchange", nullable = false, length = 50)
    private String exchange;

    @Column(name = "base_currency", nullable = false, length = 3)
    private String baseCurrency = "VND";

    @Column(name = "country_code", nullable = false, length = 2)
    private String countryCode = "VN";

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @OneToOne(mappedBy = "asset", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private StockProfile stockProfile;

    @OneToOne(mappedBy = "asset", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private StockSnapshot stockSnapshot;
}
