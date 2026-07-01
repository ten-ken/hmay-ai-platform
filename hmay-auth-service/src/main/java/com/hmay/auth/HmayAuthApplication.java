package com.hmay.auth;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication(scanBasePackages = {"com.hmay.auth","com.hmay.common"})
@EnableDiscoveryClient
@MapperScan("com.hmay.auth.mapper")
public class HmayAuthApplication {
    public static void main(String[] args) { SpringApplication.run(HmayAuthApplication.class, args); }
}
