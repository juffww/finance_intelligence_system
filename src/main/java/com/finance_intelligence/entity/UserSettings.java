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
public class UserSettings {
    @Id
    @Column(name = "user_id")
    private UUID userId;

    //@MapId: userId is fetch from user
    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "theme", nullable = false, length = 20)
    private Theme theme;

    @Column(name = "language", nullable = false, length = 10)
    private String language;

    @Column(name = "default_currency", nullable = false, length = 3)
    private String defaultCurrency = "VND";

    @Column(name = "notification_quiet_from")
    private Short notificationQuietFrom;

    @Column(name = "notification_quiet_to")
    private Short notificationQuietTo;

    // JSONB lưu layout dashboard — dùng String đơn giản, sau nâng cấp nếu cần
    @Column(name = "dashboard_layout", columnDefinition = "jsonb")
    private String dashboardLayout = "{}";

    public enum Theme {
        system, light, dark
    }
}
