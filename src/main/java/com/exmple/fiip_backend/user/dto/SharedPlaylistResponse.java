package com.exmple.fiip_backend.user.dto;

import java.time.LocalDateTime;

public record SharedPlaylistResponse(
        Long playlistId, // 플리 번호
        String title, // 플리 제목
        String coverUrl, // 커버 이미지
        LocalDateTime sharedAt // 공유한 시간

) {
}
