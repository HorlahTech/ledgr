package com.awolumate.ledgr.tennant.domain;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
@Entity 
@Table 
@Data 
@EqualsAndHashCode(callSuper  = false)
public class Tennants extends BaseEntity {

    @Column(name = "business_name")
  private    String bussinessName;
      @Column(name = "email", nullable = false, length = 255)
  private    String email;
      @Column(name = "password_hash", nullable = false, length = 255)
     private String passwordHash;
      @Column (name = "phone", nullable= true, length = 255)
      private String phone;
    



}
