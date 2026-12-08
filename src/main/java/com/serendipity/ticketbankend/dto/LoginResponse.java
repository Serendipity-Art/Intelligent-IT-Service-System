package com.serendipity.ticketbankend.dto;

import com.serendipity.ticketbankend.entity.User;
import lombok.Data;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Data
public class LoginResponse {
    private Long id;
    private String username;
    private String realName;
    private String role;
    private String token;
    public static LoginResponse form(User user,String token){
        LoginResponse loginResponse=new LoginResponse();
        loginResponse.id= user.getId();
        loginResponse.username=user.getUsername();
        loginResponse.realName= user.getRealName();
        loginResponse.role=user.getRole();
        loginResponse.token=token;
        return loginResponse;
    }
}
