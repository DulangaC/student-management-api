package com.studentapi;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
@SpringBootApplication
@OpenAPIDefinition(info=@Info(title="Student Management API", version="1.0"))
public class StudentApplication {
    public static void main(String[] args) { SpringApplication.run(StudentApplication.class, args); }
}
