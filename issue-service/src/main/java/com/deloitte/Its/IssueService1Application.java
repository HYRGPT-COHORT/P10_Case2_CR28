package com.deloitte.Its;
import org.springframework.cloud.openfeign.EnableFeignClients;	
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@EnableFeignClients
@SpringBootApplication
public class IssueService1Application {

	public static void main(String[] args) {
		SpringApplication.run(IssueService1Application.class, args);
	}

}
