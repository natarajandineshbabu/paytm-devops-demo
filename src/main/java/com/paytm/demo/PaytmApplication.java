package com.paytm.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PaytmApplication {

    @GetMapping("/")
    public String home() {
        return "Paytm DevOps Demo Application Running Successfully";
    }

    public static void main(String[] args) {
        SpringApplication.run(PaytmApplication.class, args);
    }
}
