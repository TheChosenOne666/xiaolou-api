package com.xiaolou.dogapicommon.service;



/**
 * 用户调用接口关系服务
 *
 * @author l
 * @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Service
 * @createDate 2025-12-01 14:08:35
 */

public interface InnerUserInterfaceInfoService {

    /**
     * 调用接口次数统计
     *
     * @param interfaceInfoId
     * @param userId
     * @return
     */
    boolean invokeCount(long interfaceInfoId, long userId);
}
