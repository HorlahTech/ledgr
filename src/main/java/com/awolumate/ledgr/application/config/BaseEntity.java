package com.awolumate.ledgr.application.config;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import lombok.Getter;
import lombok.Setter;


@MappedSuperclass 
@Getter 
@Setter 
public abstract class BaseEntity {
        @GeneratedValue 
        @Id 
        @Column(name = "id", nullable = false, updatable = false)
        private UUID id;

        @Column(name = "created_at", nullable = false, updatable = false)
        private Instant createdAt;
         @Column(name = "updated_at", nullable = false)
        private  Instant updatedAt;

        @PrePersist 
        void  onCreate(){
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        }
        @PreUpdate 
       void onUpdate(){
            Instant now = Instant.now();
            this.updatedAt =now;
        }
}
