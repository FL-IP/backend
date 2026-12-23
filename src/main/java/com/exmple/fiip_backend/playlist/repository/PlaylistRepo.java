package com.exmple.fiip_backend.playlist.repository;

import com.exmple.fiip_backend.playlist.dto.PlaylistCard;
import com.exmple.fiip_backend.playlist.entity.Playlist;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface PlaylistRepo extends JpaRepository<Playlist, Long> {
    long countByUserIdAndCreatedAtGreaterThanEqual(Long userId, LocalDateTime startOfDay);

    List<Playlist> findAllByUserIdOrderByCreatedAtDesc(Long userId);

    @Query("""
            select new com.exmple.fiip_backend.playlist.dto.PlaylistCard(p.id, p.title, m.nickname, p.coverUrl)
            from Playlist p join Member m on m.id = p.userId
            where p.publicPlaylist = true
            order by p.createdAt desc, p.id desc
            """)
    List<PlaylistCard> findLatestPublic(Pageable pageable);
}