package com.exmple.fiip_backend.share.repository;

import com.exmple.fiip_backend.share.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CardRepo extends JpaRepository<Card, Long> {
    Optional<Card> findByPlaylistIdAndThemeType(Long playlistId, String themeType);
}