package com.awolumate.ledgr.tennant.domain;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Tenants extends BaseEntity {

    @Column(name = "business_name")
    private String bussinessName;
    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @Column(name = "phone", nullable = true, length = 255)
    private String phone;

}
