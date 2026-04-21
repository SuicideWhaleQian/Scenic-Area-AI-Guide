package com.scenicareaaiuide.infrastructure.gataway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
/**
 * @description: ${TODO}
 * @author: 16126
 * @date: 2026/4/10 18:15
 * @version: 1.0
**/
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class,args);
        System.out.println("网关服务启动成功！(gateway)");
    }
}