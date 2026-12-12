package com.awolumate.ledgr.tennant.web;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.awolumate.ledgr.application.CurrentTenant;
import com.awolumate.ledgr.application.exception.NotFoundException;
import com.awolumate.ledgr.application.exception.ViolatedException;
import com.awolumate.ledgr.tennant.domain.Customer;
import com.awolumate.ledgr.tennant.domain.CustomerRepositories;

import tools.jackson.databind.ObjectMapper;

@Service
@Transactional(readOnly = true)
public class CustomerService {
    private final CustomerRepositories customerRepo;
    private final ObjectMapper objectMapper;

    public CustomerService(CustomerRepositories customerRepo, ObjectMapper objectMapper) {
        this.customerRepo = customerRepo;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {

        Customer customer = Customer.builder()
                .name(customerRequest.getName())
                .email(customerRequest.getEmail())
                .tennantId(CurrentTenant.require())
                .phone(customerRequest.getPhone())
                .build();
        customerRepo.save(customer);
        return objectMapper.convertValue(
                customer,
                CustomerResponse.class);
    }

    @Transactional(readOnly = true)
    public CustomerResponse getCustomerById(String customerId) {
        if (customerId.isBlank() || customerId.isEmpty()) {
            throw new ViolatedException("Provide a valid CustomerId");
        }

        final Customer customer = customerRepo
                .findByIdAndTennantId(UUID.fromString(customerId), CurrentTenant.require())
                .orElseThrow(() -> new NotFoundException("Could not find this Customer"));
        return objectMapper.convertValue(customer, CustomerResponse.class);
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> getAllCustomer() {

        List<CustomerResponse> customerResponsList = new ArrayList<>();
        final List<Customer> customers = customerRepo.findByTennantId(CurrentTenant.require())
                .orElseThrow(() -> new NotFoundException("Could not find this Customer"));
        for (Customer customer : customers) {
            customerResponsList.add(objectMapper.convertValue(customer, CustomerResponse.class));
        }
        return customerResponsList;
    }

}
