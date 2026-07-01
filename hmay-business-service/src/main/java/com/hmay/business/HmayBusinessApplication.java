package com.hmay.business;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication(scanBasePackages = {"com.hmay.business", "com.hmay.common"})
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.hmay.business.feign")
@MapperScan("com.hmay.business.mapper")
public class HmayBusinessApplication {
    public static void main(String[] args) { SpringApplication.run(HmayBusinessApplication.class, args); }
}
