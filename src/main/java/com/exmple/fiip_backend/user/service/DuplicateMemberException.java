package com.exmple.fiip_backend.user.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 회원가입 이메일이 중복됐을 때 오류남
@ResponseStatus(HttpStatus.CONFLICT)
// extends RuntimeException 409 보내라는 뜻
public class DuplicateMemberException extends RuntimeException {
    public DuplicateMemberException(String message) {
        //모르겠
        super(message);
    }
}
