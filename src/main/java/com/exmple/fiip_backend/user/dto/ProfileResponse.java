package com.exmple.fiip_backend.user.dto;


import com.exmple.fiip_backend.user.domain.Member;

public record  ProfileResponse(
        String nickname, // 닉네임
        String profileImageUrl // 이미지
) {
    public static ProfileResponse form(Member member) {
        return new ProfileResponse(
                member.getNickname(), member.getProfileImageUrl() // 프론트한테ㅔ 줄거
        );
    }
}
