package com.awolumate.ledgr.tennant.domain;
import java.util.UUID;

import com.awolumate.ledgr.application.config.BaseEntity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity 
@Table (name = "customers")
@Data 
@Builder 
@EqualsAndHashCode(callSuper = false) 
public class Customer  extends  BaseEntity{

    @Column(name = "name", nullable = false)
     private String name;
    @Column(name = "email", nullable = false)
    private  String email; 
    @Column (name = "tenant_id", nullable = false)
     private UUID tennantId;
    @Column (name = "phone")
   private   String phone;
   



}
