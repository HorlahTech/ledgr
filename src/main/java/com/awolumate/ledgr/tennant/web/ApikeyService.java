package com.awolumate.ledgr.tennant.web;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Service;

import com.awolumate.ledgr.application.CurrentTenant;
import com.awolumate.ledgr.application.config.HashUtil;
import com.awolumate.ledgr.tennant.domain.ApiKey;
import com.awolumate.ledgr.tennant.domain.ApiKeyRepositories;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;



@Service 
@Slf4j
public class ApikeyService {
    ApiKeyRepositories repositories;
    public ApikeyService(ApiKeyRepositories repositories) {
        this.repositories = repositories;
    }
 private final   SecureRandom randomKey = new SecureRandom();
        private static final Base64.Encoder BASE64_ENCODER = Base64.getUrlEncoder().withoutPadding();
@Transactional 
        public  ApikeyResponse generateKey(){
    
  byte[] randomBytes = new byte[32];
 randomKey.nextBytes(randomBytes);
 String key = BASE64_ENCODER.encodeToString(randomBytes);

String prefix = key.substring(0, 5);
String apiKey = prefix + key;
String hash = HashUtil.sha256(apiKey);
   ApikeyResponse response = ApikeyResponse.builder()
   .apiKey(apiKey)
   .isRevoked(false)
            .build();


          ApiKey shaedKey =   ApiKey.builder()
            .hash(hash).isRevoked(false)
            .prefix(prefix)
            .tenantId(CurrentTenant.require()).
            build();

repositories.save(shaedKey);
            return response;

}


}
