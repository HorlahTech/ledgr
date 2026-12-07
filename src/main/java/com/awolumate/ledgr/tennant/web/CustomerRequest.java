package com.awolumate.ledgr.tennant.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NonNull;

@Data 
public class CustomerRequest {
  @NotBlank(message = "Customer name cannot be Blank")
 private String name;
 @Email(message = "Enter a Valid email address") 
 @NotBlank (message = "Customer email cannot be Blank")
  private String email;
  
  private String phone;
}
