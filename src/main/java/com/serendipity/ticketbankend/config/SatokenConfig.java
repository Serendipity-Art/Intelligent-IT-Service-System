package com.serendipity.ticketbankend.config;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/8
 */
@Configuration
public class SatokenConfig implements WebMvcConfigurer {
  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(new SaInterceptor(handler->{
        String token= SaHolder.getRequest().getHeader(StpUtil.getTokenName());
        if(token==null){
          throw new NotLoginException("未登录",NotLoginException.NOT_TOKEN,NotLoginException.NOT_TOKEN);
        }
        Object id=StpUtil.getLoginIdByToken(token);
        if(id==null){
            throw new NotLoginException("无效token",NotLoginException.INVALID_TOKEN,NotLoginException.INVALID_TOKEN);
        }
    })).addPathPatterns("/api/ticket/**").excludePathPatterns("/api/user/login");
  }
}
