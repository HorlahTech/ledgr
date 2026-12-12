package com.awolumate.ledgr.tennant.web;

import java.time.Instant;
import java.util.UUID;

import lombok.Data;
@Data
public class CustomerResponse {

 private UUID  id;
 private String name;
 private String email;
  private String phone;
 private Instant  createdAt;

}
