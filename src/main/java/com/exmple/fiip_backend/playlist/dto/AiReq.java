package com.exmple.fiip_backend.playlist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

public class AiReq {

    private Long userId;
    @Schema(description = "최신순 탐색 목록에 공개할지 여부", defaultValue = "false")
    @JsonProperty("isPublic")
    private boolean publicPlaylist;
    private List<String> favoriteGenres;
    private boolean isPremium; // [예외/제한사항] 유료 회원 여부

    public AiReq() {}

    public Long getUserId() { return userId; }
    public boolean isPublicPlaylist() { return publicPlaylist; }
    public List<String> getFavoriteGenres() { return favoriteGenres; }
    public boolean isPremium() { return isPremium; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setFavoriteGenres(List<String> favoriteGenres) { this.favoriteGenres = favoriteGenres; }
    public void setPremium(boolean premium) { isPremium = premium; }
}