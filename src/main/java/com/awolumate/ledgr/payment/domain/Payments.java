package com.awolumate.ledgr.payment.domain;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Table 
@Data 
@Entity 
@EqualsAndHashCode(callSuper = false)
public class Payments extends BaseEntity{

    @Column (name = "refrence", nullable = false, length = 255)
    private String refrence;
    @Column (name = "amount", nullable = false)
    private long amount;

}
