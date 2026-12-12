package com.awolumate.ledgr.tennant.web;

import com.awolumate.ledgr.application.ValidPhone;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequest {
  @NotBlank(message = "Customer name cannot be Blank")
  private String name;
  @Email(message = "Enter a Valid email address")
  @NotBlank(message = "Customer email cannot be Blank")
  private String email;
  @ValidPhone
  private String phone;
}
