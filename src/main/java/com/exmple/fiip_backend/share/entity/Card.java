package com.exmple.fiip_backend.share.entity;

import jakarta.persistence.*;

@Entity
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long playlistId;
    private String themeType; // LP, CASSETTE, CD
    private String imageUrl;

    public Card() {}

    public Card(Long playlistId, String themeType, String imageUrl) {
        this.playlistId = playlistId;
        this.themeType = themeType;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public Long getPlaylistId() { return playlistId; }
    public String getThemeType() { return themeType; }
    public String getImageUrl() { return imageUrl; }
}