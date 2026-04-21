package com.example.SpringPratice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringPraticeApplication {
	public static String name = "SpringPraticeApplication";

	public void SpringPraticeApplication(String name) throws InterruptedException {
		System.out.println("SpringPraticeApplication constructor called" + name);
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringPraticeApplication.class, args);
	}

}
