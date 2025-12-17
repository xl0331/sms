package com.qinshi111.studentmanagesystem.utils;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"code","msg","data"})
public class Result {
    private int code;
    private String msg;
    private Object data;
    private static Result result;
    private Result(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    public static Result success(Object data) {
        result=new Result(200,"success",data);
        return result;
    }
    public static Result fail(Object data) {
        result=new Result(500,"fail",data);
        return result;
    }
}
