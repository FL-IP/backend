package com.exmple.fiip_backend.user.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "login_id", nullable = false, unique = true, length = 50)
    private String loginId;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 50)
    private String nickname;

    @Column(name = "current_theme", length = 30)
    private String currentTheme;

    @Column(nullable = false, length = 255)
    private String pw;

    @Column(nullable = false, length = 50)
    private String name;

    public Member(String loginId, String email, String nickname,
                  String currentTheme, String pw, String name) {
        this.loginId = loginId;
        this.email = email;
        this.nickname = nickname;
        this.currentTheme = currentTheme;
        this.pw = pw;
        this.name = name;
    }
}
