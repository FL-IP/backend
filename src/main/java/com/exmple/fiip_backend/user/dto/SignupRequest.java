package com.exmple.fiip_backend.user.dto;

// 프론트엔드가 josn을보내면 자동으로 저장됨
public record SignupRequest(
        String email,
        String nickname,
        String currentTheme,
        String pw,
        String name
) {
}
