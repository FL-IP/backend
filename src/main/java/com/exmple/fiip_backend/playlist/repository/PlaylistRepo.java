package com.exmple.fiip_backend.playlist.repository;

import com.exmple.fiip_backend.playlist.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaylistRepo extends JpaRepository<Playlist, Long> {

    // 무료 이용자의 오늘 AI 추천 생성 횟수 조회용
    long countByUserId(Long userId);
}