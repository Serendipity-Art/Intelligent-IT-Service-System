package com.serendipity.ticketbankend.service.Impl;

import cn.dev33.satoken.stp.StpUtil;
import com.serendipity.ticketbankend.dto.LoginRequest;
import com.serendipity.ticketbankend.dto.LoginResponse;
import com.serendipity.ticketbankend.entity.User;
import com.serendipity.ticketbankend.mapper.UserMapper;
import com.serendipity.ticketbankend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user=userMapper.getPasswordByUsername(loginRequest.getUsername());
        if(user==null){
            throw new IllegalArgumentException("用户不存在");
        }
        if(!user.getPassword().equals(loginRequest.getPassword())){
            throw new IllegalArgumentException("密码不正确");
        }
        StpUtil.login(user.getId());
        String token=StpUtil.getTokenValue();
        return LoginResponse.form(user,token);
    }
}
