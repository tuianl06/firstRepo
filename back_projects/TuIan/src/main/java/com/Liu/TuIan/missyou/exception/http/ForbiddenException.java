package com.Liu.TuIan.missyou.exception.http;
//403错误代码
public class ForbiddenException extends HttpException {
    public ForbiddenException(int code) {
        this.code = code;
        this.httpStatusCode = 403;
    }
}
