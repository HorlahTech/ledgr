package com.awolumate.ledgr.tennant.domain;

import org.springframework.stereotype.Service;

@Service 
public class TenantsService {
private  TennantsRepositories tennantsRepositories;

public TenantsService(TennantsRepositories tennantsRepositories) {
    this.tennantsRepositories = tennantsRepositories;
}


void  createUser(){

}

}
