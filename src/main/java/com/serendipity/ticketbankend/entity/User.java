package com.serendipity.ticketbankend.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
@Data
public class User {
    private long id;
    private String username;
    private String password;
    private String realName;
    private String role;
    private LocalDateTime createTime;
}
