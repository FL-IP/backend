package com.exmple.fiip_backend.playlist.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;
    private String audioUrl;

    @ElementCollection
    @CollectionTable(name = "song_tags", joinColumns = @JoinColumn(name = "song_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    protected Song() {}

    public Song(String title, String artist, String audioUrl, List<String> tags) {
        this.title = title;
        this.artist = artist;
        this.audioUrl = audioUrl;
        this.tags = tags;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAudioUrl() { return audioUrl; }
    public List<String> getTags() { return tags; }
}