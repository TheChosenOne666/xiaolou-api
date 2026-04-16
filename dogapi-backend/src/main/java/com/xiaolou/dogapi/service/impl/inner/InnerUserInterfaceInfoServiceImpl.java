package com.xiaolou.dogapi.service.impl.inner;

import com.xiaolou.dogapi.service.UserInterfaceInfoService;
import com.xiaolou.dogapicommon.service.InnerUserInterfaceInfoService;
import org.apache.dubbo.config.annotation.DubboService;

import javax.annotation.Resource;

@DubboService
public class InnerUserInterfaceInfoServiceImpl implements InnerUserInterfaceInfoService {

    @Resource
    private UserInterfaceInfoService userInterfaceInfoService;

    @Override
    @DubboService
    public boolean invokeCount(long interfaceInfoId, long userId) {
        // 调用注入的userInterfaceInfoService的invokeCount方法
        return userInterfaceInfoService.invokeCount(interfaceInfoId, userId);
    }
}
