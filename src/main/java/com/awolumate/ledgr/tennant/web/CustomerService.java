package com.awolumate.ledgr.tennant.web;

import org.springframework.stereotype.Service;

import com.awolumate.ledgr.application.CurrentTenant;
import com.awolumate.ledgr.tennant.domain.Customer;
import com.awolumate.ledgr.tennant.domain.CustomerRepositories;

import jakarta.transaction.Transactional;
import tools.jackson.databind.ObjectMapper;
@Service 
public class CustomerService {
private final CustomerRepositories customerRepo;
    private final ObjectMapper objectMapper;

public CustomerService(CustomerRepositories customerRepo, ObjectMapper objectMapper) {
        this.customerRepo = customerRepo;
        this.objectMapper = objectMapper;
    }


@Transactional 
public CustomerResponse  createCustomer( CustomerRequest customerRequest){

  Customer customer =  Customer.builder()
  .name(customerRequest.getName())
  .email(customerRequest.getEmail())
  .tennantId(CurrentTenant.require())
  .phone(customerRequest.getPhone())
  .build();
  customerRepo.save(customer);
return  objectMapper.convertValue(
    customer,
      CustomerResponse.class);
}

}
