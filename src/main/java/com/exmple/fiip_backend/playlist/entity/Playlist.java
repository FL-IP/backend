package com.exmple.fiip_backend.playlist.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "playlists")
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String title;

    @Column(name = "is_public", nullable = false)
    @ColumnDefault("false")
    private boolean publicPlaylist;

    private String coverUrl;

    @ElementCollection
    @CollectionTable(name = "playlist_song_ids", joinColumns = @JoinColumn(name = "playlist_id"))
    @Column(name = "song_id")
    private List<Long> songIds = new ArrayList<>();

    private LocalDateTime createdAt;

    protected Playlist() {}

    public Playlist(Long userId, String title, List<Long> songIds) {
        this.userId = userId;
        this.title = title;
        this.songIds = songIds;
        this.createdAt = LocalDateTime.now();
    }

    public void publish(String coverUrl) {
        this.publicPlaylist = true;
        this.coverUrl = coverUrl;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getTitle() { return title; }
    public List<Long> getSongIds() { return songIds; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}