package com.awolumate.ledgr.tennant;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.awolumate.ledgr.tennant.web.ApikeyResponse;
import com.awolumate.ledgr.tennant.web.ApikeyService;
import com.awolumate.ledgr.tennant.web.CustomerRequest;
import com.awolumate.ledgr.tennant.web.CustomerResponse;
import com.awolumate.ledgr.tennant.web.CustomerService;

import jakarta.validation.Valid;
@EnableMethodSecurity 
public class TenantController {

    CustomerService customerService;
    ApikeyService apikeyService;

    public TenantController(CustomerService customerService, ApikeyService apikeyService) {
        this.customerService = customerService;
        this.apikeyService = apikeyService;
    }
    
@PostMapping (name = "/customer")
@PreAuthorize("hasRole('OWNER')")
ResponseEntity<CustomerResponse> createCustomer(@RequestBody  @Valid CustomerRequest request){
   return  ResponseEntity.status(201).body(customerService.createCustomer(request));
}
@PostMapping (name = "/apikey")
ResponseEntity<ApikeyResponse> createApikey()
{
return ResponseEntity.status(HttpStatus.ACCEPTED).body(apikeyService.generateKey());
}

}
