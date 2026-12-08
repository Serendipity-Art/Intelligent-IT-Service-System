package com.serendipity.ticketbankend.common;

import lombok.Data;

/**
 * 正在努力学习Java的小白
 *
 * @author Serendipity
 * @date 2026/12/7
 */
@Data
public class Result<T> {
    /*状态码200成功,其他失败*/
    private Integer code;
    /*提示信息*/
    private String msg;
    /*业务数据*/
    private T data;
    public static <T> Result<T> success(T data){
        Result<T> r=new Result<>();
        r.setCode(200);
        r.setMsg("OK");
        r.setData(data);
        return r;
    }
    public static <T> Result<T> success(){return success(null);}
    public static <T> Result<T> error(String msg){ return error(500, msg); }    // 简写：默认500
    public static <T> Result<T> error(Integer code, String msg){                     // 完整版：自定义code
        Result<T> r = new Result<>();
        r.setCode(code);
        r.setMsg(msg);
        return r;
    }
    public static <T> Result<T> error(Integer code, String msg, T data){             // 带数据的失败
        Result<T> r = new Result<>();
        r.setCode(code);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }
}
