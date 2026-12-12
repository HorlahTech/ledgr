package com.awolumate.ledgr.tennant.domain;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;





public interface CustomerRepositories extends  JpaRepository<Customer, UUID>{

Optional<Customer> findByIdAndTennantId(UUID customerId, UUID tenantId );
Optional<List<Customer>> findByTennantId(UUID tennantId);
}
