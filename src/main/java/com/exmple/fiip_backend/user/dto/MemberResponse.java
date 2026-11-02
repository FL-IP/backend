package com.exmple.fiip_backend.user.dto;

import com.exmple.fiip_backend.user.domain.Member;

// 회원정보를 프론트에 응답할 때 사용하는 클래스
public record MemberResponse(
        Long id,
        String email,
        String nickname,
        String currentTheme,
        String name
)
{
    public static MemberResponse from(Member member) {
        return new MemberResponse(
                member.getId(),
                member.getEmail(),
                member.getNickname(),
                member.getCurrentTheme(),
                member.getName()
        );
    }
}
