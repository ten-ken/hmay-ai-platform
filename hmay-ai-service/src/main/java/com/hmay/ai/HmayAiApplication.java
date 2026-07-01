package com.hmay.ai;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {"com.hmay.ai","com.hmay.common"})
@EnableDiscoveryClient
public class HmayAiApplication {
    public static void main(String[] args) { SpringApplication.run(HmayAiApplication.class, args); }
}
