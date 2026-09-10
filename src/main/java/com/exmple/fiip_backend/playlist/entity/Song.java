package com.exmple.fiip_backend.playlist.entity;

package playlist.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;
    private String audioUrl;

    @ElementCollection
    private List<String> tags;

    public Song() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAudioUrl() { return audioUrl; }
    public List<String> getTags() { return tags; }
}