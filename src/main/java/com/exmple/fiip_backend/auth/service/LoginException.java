package com.exmple.fiip_backend.auth.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 오류가 발생하면 프론트에 401
@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class LoginException extends RuntimeException {

    //로그인 실페 이유를 받는다
    public LoginException(String message) {
        //오류 메세지로 저장
        super(message);
    }
}