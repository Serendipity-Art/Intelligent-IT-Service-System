package com.serendipity.ticketbankend.service;

import com.serendipity.ticketbankend.dto.LoginRequest;
import com.serendipity.ticketbankend.dto.LoginResponse;
import com.serendipity.ticketbankend.entity.User;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
public interface UserService {
    LoginResponse login(LoginRequest loginRequest);
}