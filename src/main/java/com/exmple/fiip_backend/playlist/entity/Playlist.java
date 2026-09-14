package com.exmple.fiip_backend.playlist.service;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String title;

    @ElementCollection
    private List<Long> songIds;

    public Playlist() {}

    public Playlist(Long userId, String title, List<Long> songIds) {
        this.userId = userId;
        this.title = title;
        this.songIds = songIds;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getTitle() { return title; }
    public List<Long> getSongIds() { return songIds; }
}