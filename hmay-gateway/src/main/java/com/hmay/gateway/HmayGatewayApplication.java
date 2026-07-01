package com.hmay.gateway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {"com.hmay.gateway","com.hmay.common"},
    exclude = {DataSourceAutoConfiguration.class})
@EnableDiscoveryClient
public class HmayGatewayApplication {
    public static void main(String[] args) { SpringApplication.run(HmayGatewayApplication.class, args); }
}