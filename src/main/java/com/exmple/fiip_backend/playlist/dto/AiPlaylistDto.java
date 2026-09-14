package com.exmple.fiip_backend.playlist.service;

import java.util.List;

public class AiPlaylistDto {

    private Long playlistId;
    private String title;
    private List<SongDto> songs;
    private String shareUrl; // [동작] 바로 공유할 수 있는 URL

    public AiPlaylistDto(Long playlistId, String title, List<SongDto> songs, String shareUrl) {
        this.playlistId = playlistId;
        this.title = title;
        this.songs = songs;
        this.shareUrl = shareUrl;
    }

    public Long getPlaylistId() { return playlistId; }
    public String getTitle() { return title; }
    public List<SongDto> getSongs() { return songs; }
    public String getShareUrl() { return shareUrl; }
}