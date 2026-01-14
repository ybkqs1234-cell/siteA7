package com.oshi.OshiStock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

// 关键：扫描controller包（com.oshi.OshiStock.controller）
@SpringBootApplication
@ComponentScan(basePackages = "com.oshi.OshiStock")
public class OshiStockApplication {
    public static void main(String[] args) {
        SpringApplication.run(OshiStockApplication.class, args);
    }
}