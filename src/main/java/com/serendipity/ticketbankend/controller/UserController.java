package com.serendipity.ticketbankend.controller;

import com.serendipity.ticketbankend.common.Result;
import com.serendipity.ticketbankend.dto.LoginRequest;
import com.serendipity.ticketbankend.dto.LoginResponse;
import com.serendipity.ticketbankend.entity.User;
import com.serendipity.ticketbankend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
@RestController
@RequestMapping("/user")
public class UserController {
    // /api/user/login
    @Autowired
    UserService userService;
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody @Validated LoginRequest loginRequest){
        return Result.success(userService.login(loginRequest));
    }
}
