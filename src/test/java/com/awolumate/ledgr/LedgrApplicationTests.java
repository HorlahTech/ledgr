package com.awolumate.ledgr;


import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.testcontainers.utility.TestcontainersConfiguration;

import com.awolumate.ledgr.application.exception.NotFoundException;
import com.awolumate.ledgr.application.exception.ViolatedException;

@SpringBootTest
@Import(PostgressContainer.class) 
class LedgrApplicationTests {

	
}
