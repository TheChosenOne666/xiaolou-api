package com.xiaolou.dogapi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaolou.dogapi.common.ErrorCode;
import com.xiaolou.dogapi.exception.BusinessException;
import com.xiaolou.dogapi.service.UserInterfaceInfoService;
import com.xiaolou.dogapi.mapper.UserInterfaceInfoMapper;
import com.xiaolou.dogapicommon.model.entity.UserInterfaceInfo;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;



/**
 * 用户调用接口关系服务实现类
 *
 * @author l
 * @description 针对表【user_interface_info(用户调用接口关系)】的数据库操作Service实现
 * @createDate 2025-12-01 14:08:35
 */
@Service
public class UserInterfaceInfoServiceImpl extends ServiceImpl<UserInterfaceInfoMapper, UserInterfaceInfo>
        implements UserInterfaceInfoService {

    @Override
    public void validUserInterfaceInfo(UserInterfaceInfo userInterfaceInfo, boolean add) {
        if (userInterfaceInfo == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        Long userId = userInterfaceInfo.getUserId();
        Long interfaceInfoId = userInterfaceInfo.getInterfaceInfoId();
        Integer totalNum = userInterfaceInfo.getTotalNum();
        Integer leftNum = userInterfaceInfo.getLeftNum();

        // 创建时，所有参数必须非空
        if (add) {
            if (ObjectUtils.anyNull(userId, interfaceInfoId, totalNum, leftNum)){
                throw new BusinessException(ErrorCode.PARAMS_ERROR);
            }
            if(userId <= 0 || interfaceInfoId <= 0){
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "接口或用户不存在");
            }
            if(totalNum < 0 || leftNum < 0){
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数错误");
            }
        }
    }


    @Override
    public boolean invokeCount(long interfaceInfoId, long userId) {
        if(interfaceInfoId <= 0 || userId <= 0){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        UpdateWrapper<UserInterfaceInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("interfaceInfoId", interfaceInfoId)
                .eq("userId", userId)
                // 确保剩余次数大于0.，才能进行扣减操作
                .gt("leftNum", 0)
                // setSql方法用于设置要更新的sql语句，这里通过sql表达式实现两个字段的更新操作
                .setSql("leftNum = leftNum - 1, totalNum = totalNum + 1");
        // update方法执行更新操作，并返回更新是否成功的结果
        return this.update(updateWrapper);
    }
}

