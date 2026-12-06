package com.sanku.aws.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/")
public class AwsSpringBootApplication {
    public static void main(String[] args) {
        System.out.println("Running..............>>>>>>>>>>>>>>>>>>>>>");
        SpringApplication.run(AwsSpringBootApplication.class, args);
    }

    @GetMapping
    public String applicationStatus() {
        return "Application is up and running !";
    }

    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        return "Hi " + name + " Welcome TO AWS Services Practice Example";
    }

}
