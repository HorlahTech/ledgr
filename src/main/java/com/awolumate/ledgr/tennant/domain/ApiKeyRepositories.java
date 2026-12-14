package com.awolumate.ledgr.tennant.domain;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ApiKeyRepositories extends JpaRepository<ApiKey, UUID> {
    Optional<ApiKey> findByPrefix(String prefix);
    @Query(value = "SELECT tenant_id AS tenantId, hash, revoked_at AS revokedAt FROM find_api_key(:prefix)",
       nativeQuery = true)
Optional<ApikeyLookup> lookupForLogin(@Param("prefix") String prefix);
}
