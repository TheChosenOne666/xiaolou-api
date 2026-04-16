package com.xiaolou.dogapiinterface;

import com.xiaolou.dogapiclientsdk.DogApiClientConfig;
import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(DogApiClientConfig.class)
@SpringBootApplication
public class DogapiInterfaceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DogapiInterfaceApplication.class, args);
    }

}
