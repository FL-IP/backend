package com.exmple.fiip_backend.user.dto;

public record SignupRequest(
        String loginId,
        String email,
        String nickname,
        String currentTheme,
        String pw,
        String name
) {
}
