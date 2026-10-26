package com.exmple.fiip_backend.user.dto;

import com.exmple.fiip_backend.user.domain.Member;

public record MemberResponse(
        Long id,
        String loginId,
        String email,
        String nickname,
        String currentTheme,
        String name
) {
    public static MemberResponse from(Member member) {
        return new MemberResponse(
                member.getId(),
                member.getLoginId(),
                member.getEmail(),
                member.getNickname(),
                member.getCurrentTheme(),
                member.getName()
        );
    }
}
