package com.exmple.fiip_backend.playlist.repository;

import com.exmple.fiip_backend.playlist.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PlaylistRepo extends JpaRepository<Playlist, Long> {
    long countByUserIdAndCreatedAtGreaterThanEqual(Long userId, LocalDateTime startOfDay);

    List<Playlist> findAllByUserIdOrderByCreatedAtDesc(Long userId);
}