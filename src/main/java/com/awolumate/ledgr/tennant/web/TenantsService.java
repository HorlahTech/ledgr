package com.awolumate.ledgr.tennant.web;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.awolumate.ledgr.tennant.domain.TennantsRepositories;

import jakarta.transaction.Transactional;

@Service 
public class TenantsService {
private final TennantsRepositories tennantsRepositories;

public TenantsService(TennantsRepositories tennantsRepositories) {
    this.tennantsRepositories = tennantsRepositories;
}



 
}
