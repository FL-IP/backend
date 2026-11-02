package com.exmple.fiip_backend.share.dto;

public class CardReq {

    private Long playlistId;
    private String themeType; // LP, CASSETTE, CD

    public CardReq() {}

    public Long getPlaylistId() { return playlistId; }
    public String getThemeType() { return themeType; }

    public void setPlaylistId(Long playlistId) { this.playlistId = playlistId; }
    public void setThemeType(String themeType) { this.themeType = themeType; }
}