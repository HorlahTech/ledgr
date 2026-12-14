package com.awolumate.ledgr.tennant.domain;

import java.time.Instant;
import java.util.UUID;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Entity
@Table(name = "apikey")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ApiKey extends BaseEntity {
    @Column(name = "prefix", nullable = false)
    private String prefix;
    @Column(name = "hash", nullable = false)
    private String hash;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;
    @Column(name = "revoked_at")
    private Instant revokedAt;

}
