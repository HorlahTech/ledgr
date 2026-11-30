package com.awolumate.ledgr;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;



public class ModulithTest {
 ApplicationModules modules = ApplicationModules.of(LedgrApplication.class);


 @Test 
 void verifyModule(){

    modules.verify();
 }

}
