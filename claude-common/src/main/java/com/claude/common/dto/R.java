package com.claude.common.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class R<T> implements Serializable {

    private static final int SUCCESS = 200;
    private static final int FAIL = 500;

    private int code;
    private String message;
    private T data;

    public static <T> R<T> ok() {
        return ok(null);
    }

    public static <T> R<T> ok(T data) {
        R<T> r = new R<>();
        r.setCode(SUCCESS);
        r.setMessage("success");
        r.setData(data);
        return r;
    }

    public static <T> R<T> fail() {
        return fail("操作失败");
    }

    public static <T> R<T> fail(String message) {
        return fail(FAIL, message);
    }

    public static <T> R<T> fail(int code, String message) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setMessage(message);
        return r;
    }
}