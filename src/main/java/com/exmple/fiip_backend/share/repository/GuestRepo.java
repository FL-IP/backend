package com.exmple.fiip_backend.share.repository;

import com.exmple.fiip_backend.share.entity.GuestShare;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GuestRepo extends JpaRepository<GuestShare, Long> {
    Optional<GuestShare> findByGuestToken(String guestToken);
    Optional<GuestShare> findByPlaylistId(Long playlistId);
}