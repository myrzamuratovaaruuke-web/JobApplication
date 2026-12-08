package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

        SpringApplication.run(DemoApplication.class, args);
	}
}



//localhost:8080/h2-console
//localhost:8080/swagger-ui/index.html
//SELECT COUNT(*) FROM JOB_APPLICATION;
//SELECT AVG(SALARY) FROM JOB_APPLICATION;