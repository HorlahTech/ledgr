
package com.awolumate.ledgr.tennant.domain;

import java.time.Instant;
import java.util.UUID;

public interface ApikeyLookup {
    UUID getTenantId();

    String getHash();

    Instant getRevokedAt();
}