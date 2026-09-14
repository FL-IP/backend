package com.exmple.fiip_backend.playlist.service;

import java.util.List;

public class AiReq {

    private Long userId;
    private List<String> favoriteGenres;
    private boolean isPremium; // [예외/제한사항] 유료 회원 여부

    public AiReq() {}

    public Long getUserId() { return userId; }
    public List<String> getFavoriteGenres() { return favoriteGenres; }
    public boolean isPremium() { return isPremium; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setFavoriteGenres(List<String> favoriteGenres) { this.favoriteGenres = favoriteGenres; }
    public void setPremium(boolean premium) { isPremium = premium; }
}