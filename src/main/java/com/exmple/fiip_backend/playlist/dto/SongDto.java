package com.exmple.fiip_backend.playlist.dto;

package playlist.dto;

public class SongDto {

    private Long id;
    private String title;
    private String artist;
    private String audioUrl;

    public SongDto(Long id, String title, String artist, String audioUrl) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.audioUrl = audioUrl;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getAudioUrl() { return audioUrl; }
}