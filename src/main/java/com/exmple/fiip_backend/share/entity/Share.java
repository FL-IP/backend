package com.exmple.fiip_backend.share.entity;

package share.entity;

import jakarta.persistence.*;

@Entity
public class Share {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long playlistId;
    private String shareToken;

    public Share() {}

    public Share(Long playlistId, String shareToken) {
        this.playlistId = playlistId;
        this.shareToken = shareToken;
    }

    public Long getId() { return id; }
    public Long getPlaylistId() { return playlistId; }
    public String getShareToken() { return shareToken; }
}