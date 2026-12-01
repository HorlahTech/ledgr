package com.awolumate.ledgr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.awolumate.ledgr.application.config.PropertiesLogger;

@SpringBootApplication
public class LedgrApplication {

	public static void main(String[] args) {
	// SpringApplication app = new	
	SpringApplication.run(LedgrApplication.class, args);

        // app.addListeners(new PropertiesLogger(null));
        // app.run(args);

	}

}
