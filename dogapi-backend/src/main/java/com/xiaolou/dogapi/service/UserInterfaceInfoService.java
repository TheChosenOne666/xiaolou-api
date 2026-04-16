package com.xiaolou.dogapi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiaolou.dogapicommon.model.entity.UserInterfaceInfo;

/**
 * 用户调用接口关系服务
 *
 * @author l
 * @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Service
 * @createDate 2025-12-01 14:08:35
 */
public interface UserInterfaceInfoService extends IService<UserInterfaceInfo> {

    /**
     * 校验
     *
     * @param userInterfaceInfo
     * @param add
     */
    void validUserInterfaceInfo(UserInterfaceInfo userInterfaceInfo, boolean add);

    /**
     * 调用接口次数统计
     *
     * @param interfaceInfoId
     * @param userId
     * @return
     */
    boolean invokeCount(long interfaceInfoId, long userId);

}
