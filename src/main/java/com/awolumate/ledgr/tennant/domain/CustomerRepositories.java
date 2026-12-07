package com.awolumate.ledgr.tennant.domain;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepositories extends  JpaRepository<Customer, UUID>{

    
}
