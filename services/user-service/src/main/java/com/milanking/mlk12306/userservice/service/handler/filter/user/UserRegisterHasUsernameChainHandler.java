package com.milanking.mlk12306.userservice.service.handler.filter.user;

import com.milanking.mlk12306.convention.exception.ClientException;
import com.milanking.mlk12306.userservice.common.enums.UserRegisterErrorCodeEnum;
import com.milanking.mlk12306.userservice.dto.req.UserRegisterReqDTO;
import com.milanking.mlk12306.userservice.service.UserLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 用户注册用户名唯一检验
 */
@RequiredArgsConstructor
@Component
public final class UserRegisterHasUsernameChainHandler implements UserRegisterCreateChainFilter<UserRegisterReqDTO> {

    private final UserLoginService userLoginService;

    @Override
    public void handler(UserRegisterReqDTO request) {
        if(!userLoginService.hasUsername(request.getUsername())) {
            throw new ClientException(UserRegisterErrorCodeEnum.HAS_USERNAME_NOTNULL);
        }
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
