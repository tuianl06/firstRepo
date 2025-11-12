package com.Liu.TuIan.missyou.exception.http;

public class HttpException extends RuntimeException {
    protected Integer code;

    public Integer getHttpStatusCode() {
        return httpStatusCode;
    }

    public Integer getCode() {
        return code;
    }

    protected Integer httpStatusCode = 500;


}
