package com.xiaolou.dogapicommon.service;

import com.xiaolou.dogapicommon.model.entity.InterfaceInfo;


/**
 * 接口信息服务
 *
 * @author 小楼
 * @description 针对表【interface_info(接口信息)】的数据库操作Service
 * @createDate 2025-11-26 12:12:41
 */
public interface InnerInterfaceInfoService {

    /**
     * 从数据库中查询模拟接口是否存在(请求路径、请求方法，返回接口信息，为空表示不存在)
     * @Param url
     * @Param method
     * @Param requestParams
     *
     * @return
     */
    InterfaceInfo getInterfaceInfo(String url, String method);

}
