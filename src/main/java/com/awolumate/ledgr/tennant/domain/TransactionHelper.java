package com.awolumate.ledgr.tennant.domain;

import org.springframework.stereotype.Component;

import com.awolumate.ledgr.tennant.web.TenantsService;

@Component 
public class TransactionHelper {
private final  TenantsService tService;

public TransactionHelper(TenantsService tService) {
    this.tService = tService;
}



}
