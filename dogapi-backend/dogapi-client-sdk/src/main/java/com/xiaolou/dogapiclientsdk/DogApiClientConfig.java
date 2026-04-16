package com.xiaolou.dogapiclientsdk;


import com.xiaolou.dogapiclientsdk.client.DogApiClient;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 配置类
 *
 * @author xiaolou
 */
@Configuration
@ConfigurationProperties("dogapi.client")
@Data
@ComponentScan
public class DogApiClientConfig {

    private String accessKey;
    private String secretKey;

    @Bean
    public DogApiClient dogApiClient() {
        return new DogApiClient(accessKey, secretKey);
    }
}
