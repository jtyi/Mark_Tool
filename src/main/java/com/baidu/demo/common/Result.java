package com.baidu.demo.common;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//定义返回消息的数据
@Data
public class Result<T> implements Serializable {
    private Integer code;//返回状态码
    private String msg;//返回错误信息

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private T data;//返回数据
    //private List list;

    public static <T> Result<T> success(T Object){//返回成功时，状态码为1
        Result<T> result = new Result<>();
        result.data = Object;
        result.code = 1;
        return result;
    }

    public static <T> Result<T> error(String msg){//返回错误时,状态码为0
        Result<T> result = new Result<>();
        result.msg = msg;
        result.code = 0;
        return result;
    }

//    public static <T> Result<T> successList(List list){
//        Result<T> result = new Result<T>();
//        result.code = 1;
//        result.list = list;
//        return result;
//    }result

}
