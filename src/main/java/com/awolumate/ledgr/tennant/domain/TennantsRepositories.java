package com.awolumate.ledgr.tennant.domain;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TennantsRepositories extends JpaRepository<Tennants, UUID> {

    
} 
