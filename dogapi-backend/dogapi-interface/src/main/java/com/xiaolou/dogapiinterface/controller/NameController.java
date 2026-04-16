package com.xiaolou.dogapiinterface.controller;



import com.xiaolou.dogapiclientsdk.model.User;
import com.xiaolou.dogapiclientsdk.utils.SignUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

/**
 * 名称 API
 *
 * @author xiaolou
 */
@RestController
@RequestMapping("/name")
public class NameController {
    @GetMapping("/get")
    public String getNameByGet(String name) {
        return "GET：你的名字是" + name;
    }

    @PostMapping("/post")
    public String getNameByPost(@RequestParam String name) {
        return "POST：你的名字是" + name;
    }

    @PostMapping("/user")
    public String getUsernameByPost(@RequestBody User user, HttpServletRequest  request) {
//        String accessKey = request.getHeader("accessKey");
//        String nonce = request.getHeader("nonce");
//        String body = request.getHeader("body");
//        String timestamp = request.getHeader("timestamp");
//        String sign = request.getHeader("sign");
//
//        // todo实际应该是从数据库中查accessKey，由于这边模拟演示直接就写了
//        if(!accessKey.equals("xiaolou")){
//            throw new RuntimeException("无权限");
//        }
//        //校验随机数
//        if(Long.parseLong(nonce) > 10000){
//            throw new RuntimeException("无权限");
//        }
//        //校验时间和当前时间不能超过5分钟
//        long currentTime = System.currentTimeMillis() / 1000;
//        if(currentTime - Long.parseLong(timestamp) > 60 * 5){
//            throw new RuntimeException("无权限");
//        }
//        // todo校验签名，实际上secretKey应该从数据库中查
//        String secretKey = "abcdefgh";
//        String serverSign = SignUtils.genSign(body, secretKey);
//        if(!sign.equals(serverSign)){
//            throw new RuntimeException("无权限");
//        }
        String result =  "POST：用户名是" + user.getUsername();
        return result;
    }
}
