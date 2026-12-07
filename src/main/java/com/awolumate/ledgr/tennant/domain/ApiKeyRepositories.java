package com.awolumate.ledgr.tennant.domain;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiKeyRepositories extends JpaRepository<ApiKey, UUID>{

}
