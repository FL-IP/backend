package com.exmple.fiip_backend.user.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 회원가입에 필요한 값이 비어 있을때 발생
@ResponseStatus(HttpStatus.BAD_REQUEST)
// extends RuntimeException: 이 클래스를 오류로 만들어라
public class InvalidSignupException extends RuntimeException {
    public InvalidSignupException(String message) {
        super(message);
    }
}
