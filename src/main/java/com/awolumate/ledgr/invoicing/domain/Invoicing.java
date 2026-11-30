package com.awolumate.ledgr.invoicing.domain;

import com.awolumate.ledgr.application.config.BaseEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


import lombok.Getter;
import lombok.Setter;




@Getter 
@Setter 
@Table(name = "invoicing")
@Entity 

public class Invoicing extends  BaseEntity{

}
