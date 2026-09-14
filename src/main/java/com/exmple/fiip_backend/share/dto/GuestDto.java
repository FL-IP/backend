package com.exmple.fiip_backend.playlist.service;

public class GuestDto {

    private String guestUrl;
    private String guestToken;
    private Long playlistId;

    public GuestDto(String guestUrl, String guestToken, Long playlistId) {
        this.guestUrl = guestUrl;
        this.guestToken = guestToken;
        this.playlistId = playlistId;
    }

    public String getGuestUrl() { return guestUrl; }
    public String getGuestToken() { return guestToken; }
    public Long getPlaylistId() { return playlistId; }
}