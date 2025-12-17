package com.qinshi111.studentmanagesystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.qinshi111.studentmanagesystem.mapper")
public class StudentManageSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManageSystemApplication.class, args);
	}

}
