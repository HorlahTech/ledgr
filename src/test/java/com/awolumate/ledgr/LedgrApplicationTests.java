package com.awolumate.ledgr;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.modulith.test.ApplicationModuleTest;

import com.awolumate.ledgr.tennant.domain.TenantsService;
import com.awolumate.ledgr.tennant.domain.TransactionHelper;



// @ApplicationModuleTest()
@SpringBootTest 
@Import(PostgressContainer.class) 
class LedgrApplicationTests {
@Autowired 
TenantsService tenantsService;
@Autowired 
TransactionHelper transactionHelper;
	@Test 
    void isNoTransaction(){
assertFalse( tenantsService.isATrancetion());
    }

    	@Test 
    void fromHelperClass(){
assertTrue( transactionHelper.isATrancetionFromAnotherBean());
    }
}
