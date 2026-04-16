package com.xiaolou.dogapi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiaolou.dogapicommon.model.entity.InterfaceInfo;


/**
 * 接口信息服务
 *
 * @author 小楼
 * @description 针对表【interface_info(接口信息)】的数据库操作Service
 * @createDate 2025-11-26 12:12:41
 */
public interface InterfaceInfoService extends IService<InterfaceInfo> {

    /**
     * 校验
     *
     * @param interfaceInfo
     * @param add
     */
    void validInterfaceInfo(InterfaceInfo interfaceInfo, boolean add);

}
