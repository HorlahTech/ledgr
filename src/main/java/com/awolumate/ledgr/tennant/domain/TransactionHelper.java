package com.awolumate.ledgr.tennant.domain;

import org.springframework.stereotype.Component;

@Component 
public class TransactionHelper {
private  TenantsService tService;

public TransactionHelper(TenantsService tService) {
    this.tService = tService;
}

public  boolean isATrancetionFromAnotherBean(){
    return tService.transactionTets();
}

}
