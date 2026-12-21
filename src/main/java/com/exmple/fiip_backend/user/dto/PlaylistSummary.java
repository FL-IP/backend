package com.exmple.fiip_backend.user.dto;


import com.exmple.fiip_backend.playlist.entity.Playlist;

import java.time.LocalDateTime;

// record : 데이터를 담는 클래스를 짧게 만든다. 이름 뒤 괄호에 담을 값을 적으면 필드 생성자, 게터를 자동생성


// playlist에서 값 세개를 읽어서 새 객체를 만듦ㅁ
public record PlaylistSummary(
        long playlistId,
        String title,
        LocalDateTime createdAt
    ) {
    public static PlaylistSummary from(Playlist playlist) {
        return new PlaylistSummary (
                playlist.getId(),
                playlist.getTitle(),
                playlist.getCreatedAt()
        );
    }
}