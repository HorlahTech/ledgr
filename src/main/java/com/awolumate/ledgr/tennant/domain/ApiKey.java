package com.awolumate.ledgr.tennant.domain;

import java.util.UUID;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Builder;
@Builder 
@Entity 
@Table (name = "apikey")
public class ApiKey extends  BaseEntity{
@Column(name = "prefix", nullable = false)
    private  String prefix;
    @Column(name = "hash", nullable = false)
    private  String hash;
    @Column(name = "is_revoked", nullable = false)
    private  boolean isRevoked;
 @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

}
