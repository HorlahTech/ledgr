package com.awolumate.ledgr.tennant;

import java.util.List;

import org.hibernate.validator.constraints.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.awolumate.ledgr.application.config.Result;
import com.awolumate.ledgr.application.config.Resultstatus;
import com.awolumate.ledgr.tennant.web.ApikeyResponse;
import com.awolumate.ledgr.tennant.web.ApikeyService;
import com.awolumate.ledgr.tennant.web.CustomerRequest;
import com.awolumate.ledgr.tennant.web.CustomerResponse;
import com.awolumate.ledgr.tennant.web.CustomerService;

import jakarta.validation.Valid;

@RestController
// @EnableMethodSecurity
public class TenantController {

    CustomerService customerService;
    ApikeyService apikeyService;

    public TenantController(CustomerService customerService, ApikeyService apikeyService) {
        this.customerService = customerService;
        this.apikeyService = apikeyService;
    }

    @PostMapping("/customer")
    // @PreAuthorize("hasRole('OWNER')")
    ResponseEntity<Result<CustomerResponse>> createCustomer(@RequestBody @Valid CustomerRequest request) {
        final Result<CustomerResponse> result = new Result<>(customerService.createCustomer(request),
                Resultstatus.SUCCESS, "Customer Created Successully");
        return ResponseEntity.status(201).body(result);
    }

    @PostMapping("/apikey")
    ResponseEntity<Result<ApikeyResponse>> createApikey() {
        final Result<ApikeyResponse> result = new Result<>(apikeyService.generateKey(), Resultstatus.SUCCESS,
                "Api-Key Created Successfully");
        return ResponseEntity.status(201).body(result);
    }

    @DeleteMapping("/apikey/{apiKey}")
    ResponseEntity<Result<ApikeyResponse>> revokeApi(@PathVariable String apiKey) {
        apikeyService.revokeApikey(apiKey);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new Result<>(null, Resultstatus.SUCCESS,
                "Api-Key Revoked Successfully"));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<Result<CustomerResponse>> getCustomer(@PathVariable

    @UUID(message = "Must be a Valid UUID")

    String customerId) {
        final Result<CustomerResponse> result = new Result<>(customerService.getCustomerById(customerId),
                Resultstatus.SUCCESS, "Customer retrieved Successfully");
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/customer")
    public ResponseEntity<Result<List<CustomerResponse>>> getallCustomer() {
        final Result<List<CustomerResponse>> result = new Result<>(customerService.getAllCustomer(),
                Resultstatus.SUCCESS, "Retrieved all Customer Successfully");
        return ResponseEntity.status(200).body(result);
    }

}
