package com.exmple.fiip_backend.user.domain;


import jakarta.persistence.*;

import java.time.LocalDateTime;


// 플리를 저장
@Entity
@Table ( // 테입ㄹ 만들기
        name = "saved_playlists",
        uniqueConstraints = @UniqueConstraint(columnNames = {"member_id", "playlist_id"}) // 중복되면 저장을 막음
)
public class SavedPlaylist {

    @Id // 기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB가 자동으로 번호를 만들어준다
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId; // 회원의 id

    @Column(name = "playlist_id", nullable = false)
    private Long playlistId; // 플리 id

    @Column(nullable = false)
    private LocalDateTime savedAt; // 보관한 시각

    protected SavedPlaylist() {

    }

    public SavedPlaylist(Long id, Long memberId, Long playlistId) {
        this.id = id;
        this.memberId = memberId;
        this.playlistId = playlistId;
        this.savedAt = LocalDateTime.now();
    }
}
