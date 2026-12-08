package com.serendipity.ticketbankend.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
//Spring 的 @ExceptionHandler 不是按方法书写顺序匹配的，而是按异常类型的继承层次"最具体优先"匹配
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(NullPointerException.class)      // 专门接空指针
    public Result<Void> handleNPE(Exception e) { return Result.error(e.getMessage()); }

    @ExceptionHandler(RuntimeException.class)          // 专门接运行时异常
    public Result<Void> handleRuntime(Exception e) { return Result.error("运行时异常:"+e.getMessage()); }

    @ExceptionHandler(IllegalAccessException.class)          // 专门接运行时异常
    public Result<Void> handleIllegal(Exception e) { return Result.error(400,e.getMessage()); }

    @ExceptionHandler(Exception.class)                 // 兜底，接所有其他异常
    public Result<Void> handleAll(Exception e) {
        e.printStackTrace();
        return Result.error("服务器内部异常:"+e.getMessage());}
}
