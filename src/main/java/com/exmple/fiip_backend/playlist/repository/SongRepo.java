package com.exmple.fiip_backend.playlist.repository;

import com.exmple.fiip_backend.playlist.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface SongRepo extends JpaRepository<Song, Long> {

    @Query(value = "SELECT DISTINCT s.* FROM songs s " +
            "JOIN song_tags st ON s.id = st.song_id " +
            "WHERE st.tag IN (:tags) " +
            "ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<Song> findRandomByTags(@Param("tags") List<String> tags, @Param("limit") int limit);

    @Query(value = "SELECT DISTINCT s.* FROM songs s " +
            "JOIN song_tags st ON s.id = st.song_id " +
            "WHERE st.tag IN (:genres) " +
            "ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<Song> findRandomByGenres(@Param("genres") List<String> genres, @Param("limit") int limit);

    Optional<Song> findByItunesTrackId(Long itunesTrackId);
}