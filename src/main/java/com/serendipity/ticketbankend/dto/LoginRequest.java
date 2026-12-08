package com.serendipity.ticketbankend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
@Data
public class LoginRequest {
    //入参的两个参数
    @NotBlank(message = "用户名不能为空")
    private String username;
    private String password;
}
