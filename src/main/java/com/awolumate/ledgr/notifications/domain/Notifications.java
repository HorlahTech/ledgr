package com.awolumate.ledgr.notifications.domain;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data 
@Table 
@Entity 
@EqualsAndHashCode (callSuper = false)
public class Notifications  extends  BaseEntity{

}
