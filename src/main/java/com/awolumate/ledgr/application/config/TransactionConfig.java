package com.awolumate.ledgr.application.config;


import java.util.UUID;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.EntityManagerHolder;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.awolumate.ledgr.application.CurrentTenant;

import jakarta.persistence.EntityManager;

@Configuration
public class TransactionConfig {

    @Bean
    public JpaTransactionManager transactionManager(jakarta.persistence.EntityManagerFactory emf) {
        return new JpaTransactionManager(emf) {
            @Override
            protected void doBegin(Object transaction, TransactionDefinition definition) {
              
              UUID tenantId = CurrentTenant.require();
                super.doBegin(transaction, definition);

                
                if (tenantId != null) {
                    EntityManagerHolder emHolder = (EntityManagerHolder)
                            TransactionSynchronizationManager.getResource(getEntityManagerFactory());
                    if (emHolder != null) {
                        EntityManager em = emHolder.getEntityManager();
                        em.createNativeQuery("SELECT set_config('app.tenant_id', :tenantId, true)")
                          .setParameter("tenantId", tenantId.toString())
                          .getSingleResult();
                    }
                }
            }
        };
    }
}
