package com.awolumate.ledgr.ledger.domain;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data 
@Table(name = "ledger")
@Entity 
@EqualsAndHashCode (callSuper = false)
public class Ledger extends BaseEntity {

}
