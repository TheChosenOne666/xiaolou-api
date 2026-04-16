package com.xiaolou.dogapi.service;

import com.xiaolou.dogapi.model.entity.PostThumb;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xiaolou.dogapicommon.model.entity.User;

/**
 * 帖子点赞服务
 *
 * @author <a href="https://github.com/TheChosenOne666">小楼</a>
 * @from <a href="https://github.com/TheChosenOne666">TheChosenOne666</a>
 */
public interface PostThumbService extends IService<PostThumb> {

    /**
     * 点赞
     *
     * @param postId
     * @param loginUser
     * @return
     */
    int doPostThumb(long postId, User loginUser);

    /**
     * 帖子点赞（内部服务）
     *
     * @param userId
     * @param postId
     * @return
     */
    int doPostThumbInner(long userId, long postId);
}
