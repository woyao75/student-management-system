package com.woyao.librarymanagementsystem.pojo;

public class Result {
    private Integer code;
    private String msg;
    private Object data;

    public static Result success(){
        return Result.success(null);
    }

    public static Result success(Object data){
        Result result = new Result();
        result.code = 1;
        result.msg = "success";
        result.data = data;
        return result;
    }

    public static Result error(String msg){
        Result result = new Result();
        result.code = 0;
        result.msg = msg;
        result.data = null;
        return result;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public Object getData() {
        return data;
    }
}
