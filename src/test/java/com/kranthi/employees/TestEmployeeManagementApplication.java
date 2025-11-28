package com.kranthi.employees;

import org.springframework.boot.SpringApplication;

public class TestEmployeeManagementApplication {

	public static void main(String[] args) {
		SpringApplication.from(EmployeeManagementApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
