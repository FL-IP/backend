package com.exmple.fiip_backend.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
// 클래스 안에 있는 모든 필드를 받는 생성자를 자동으로 만들어줌
@AllArgsConstructor
public class LoginResponse {
    // JWT토큰을 저장할 공간
    private final String accessToken;

    // @AllArgsConstructor 에로 대체
    // public LoginResponse(String accessToken) {
    //  this.accessToken=accessToken;
    // }

}
