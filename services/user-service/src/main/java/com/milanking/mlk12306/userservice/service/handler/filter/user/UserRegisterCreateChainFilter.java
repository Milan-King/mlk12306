package com.milanking.mlk12306.userservice.service.handler.filter.user;

import com.milanking.mlk12306.designpattern.chain.AbstractChainHandler;
import com.milanking.mlk12306.userservice.common.enums.UserChainMarkEnum;
import com.milanking.mlk12306.userservice.dto.req.UserRegisterReqDTO;

/**
 * 用户注册责任链过滤器
 */
public interface UserRegisterCreateChainFilter<T extends UserRegisterReqDTO> extends AbstractChainHandler<UserRegisterReqDTO> {

    @Override
    default String mark() {
        return UserChainMarkEnum.USER_REGISTER_FILTER.name();
    }
}
