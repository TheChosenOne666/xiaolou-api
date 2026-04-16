package com.xiaolou.dogapicommon.service;

import com.xiaolou.dogapicommon.model.entity.User;



/**
 * 用户调用接口关系服务
 *
 * @author l
 * @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Service
 * @createDate 2025-12-01 14:08:35
 */
public interface InnerUserService {

    /**
     * 数据库中查是否已分配给用户秘钥(根据 accessKey 拿到用户信息，返回用户信息，为空表示不存在)
     *
     * @param accessKey
     * @return
     */
    User getInvokeUser(String accessKey);

}
