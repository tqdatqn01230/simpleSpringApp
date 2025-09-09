package com.dattq.simpleSpringApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class SimpleSpringAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleSpringAppApplication.class, args);
	}

}
