package com.exmple.fiip_backend.user.dto;

public record ProfileUpdateRequest (
        String nickname,
        String profileImageUrl,
        boolean resetProfileImage
) {}
