package com.serendipity.ticketbankend.mapper;

import com.serendipity.ticketbankend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
@Mapper
public interface UserMapper {
        @Select("select * from t_user where username=#{username}")
        User getPasswordByUsername(String username);
}
