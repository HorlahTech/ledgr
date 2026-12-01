package com.awolumate.ledgr.tennant.domain;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import jakarta.transaction.Transactional;

@Service 
public class TenantsService {
private  TennantsRepositories tennantsRepositories;

public TenantsService(TennantsRepositories tennantsRepositories) {
    this.tennantsRepositories = tennantsRepositories;
}

@Transactional 
boolean  transactionTets(){
return TransactionSynchronizationManager.isActualTransactionActive();
}
 public boolean isATrancetion(){
    return transactionTets();
}
}
