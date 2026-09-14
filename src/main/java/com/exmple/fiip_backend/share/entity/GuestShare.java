package com.exmple.fiip_backend.share.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class GuestShare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long playlistId;
    private String guestToken;
    private LocalDateTime createdAt;

    public GuestShare() {}

    public GuestShare(Long playlistId, String guestToken) {
        this.playlistId = playlistId;
        this.guestToken = guestToken;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getPlaylistId() { return playlistId; }
    public String getGuestToken() { return guestToken; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}