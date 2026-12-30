package com.exmple.fiip_backend.user.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity // 엔티티로 지정
@Table( // DB설정
        name = "shared_playlists", // 이름
        uniqueConstraints = @UniqueConstraint( // 중복 방지
                columnNames = {"member_id", "playlist_id"} // 두개가 중복되면 안됨 1, 10이 있는데 또 있는 그런거
        )
)

public class SharedPlaylist {

    // 고유 id
    @Id // 기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // 공유한 회원 번호
    @Column(name = "member_id", nullable = false)
    private Long memberId;


    //  공유한 플리 번호
    @Column(nullable = false)
    private Long playlistId;

    // 공유한 시각
    @Column(nullable = false)
    private LocalDateTime sharedAt;


    protected SharedPlaylist() {

    }

    public SharedPlaylist(Long memberId, Long playlistId) {
        this.memberId = memberId;
        this.playlistId = playlistId;
        this.sharedAt = LocalDateTime.now();
    }
}