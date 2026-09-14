package com.exmple.fiip_backend.playlist.service;

public class CardDto {

    private Long cardId;
    private Long playlistId;
    private String themeType;
    private String imageUrl;

    public CardDto(Long cardId, Long playlistId, String themeType, String imageUrl) {
        this.cardId = cardId;
        this.playlistId = playlistId;
        this.themeType = themeType;
        this.imageUrl = imageUrl;
    }

    public Long getCardId() { return cardId; }
    public Long getPlaylistId() { return playlistId; }
    public String getThemeType() { return themeType; }
    public String getImageUrl() { return imageUrl; }
}