package com.xiaolou.dogapiinterface;

import com.xiaolou.dogapiclientsdk.client.DogApiClient;
import com.xiaolou.dogapiclientsdk.model.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DogapiInterfaceApplicationTests {
    @Resource
    private DogApiClient dogApiClient;
    @Test
    void contextLoads() {
        String getResult = dogApiClient.getNameByGet("xiaolou");
        User user = new User();
        user.setUsername("xiaoloudog");
        String postUserResult = dogApiClient.getUsernameByPost(user);
        System.out.println(getResult);
        System.out.println(postUserResult);
    }

}
