package com.example.bt01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.bt01", "com.bank.digital"})
public class Bt01Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt01Application.class, args);
    }

}
