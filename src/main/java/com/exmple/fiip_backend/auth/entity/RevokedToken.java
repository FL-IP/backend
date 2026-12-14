package com.exmple.fiip_backend.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;


@Entity // 객체를 DB에 저정, 조회
@Table(name = "revoked_tokens") // DB의 이름 저장
public class RevokedToken {

    @Id // 기본키
    @Column(length = 36) // 칼럼길이를 36글자로 제한
    private String tokenId;

    @Column(nullable = false)
    private Instant expireAt;

    protected RevokedToken() {

    }

    public RevokedToken(String tokenId, Instant expireAt) {
        this.tokenId = tokenId;
        this.expireAt = expireAt;
    }
}
