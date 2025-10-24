package com.study.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class ThisIsSpringbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThisIsSpringbootApplication.class, args);
	}

}
