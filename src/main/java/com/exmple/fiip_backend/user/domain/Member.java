package com.exmple.fiip_backend.user.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

@Entity // 이 클래스를 DB테이블과 연결
@Getter // 조회 메서드를 자동 생성
@Table(name = "users") // 연결할 테이블이름 : users
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA가 사용할 빈 생성자를 자동 생성
public class Member {

    @Id // 기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 회원이 저장될 때 자동으로 만들어 달라
    private Long id;

    @Column(name = "email", nullable = false, unique = true, length = 50)
    // 칼럼 이름 email, 필수값, 같은 이매일 중복X, 최대 50자
    private String email;

    @Column(nullable = false, length = 50)
    // 필수값, 최대 50자
    private String nickname;

    @Column(name = "current_theme", length = 30)
    // 칼럼 이름 current_theme, 최대 30자
    private String currentTheme;

    @Column(nullable = false, length = 255)
    // 필수값, 255자
    private String pw;

    @Column(nullable = false, length = 50)
    // 필수값, 최대50자
    private String name;

    @Column(name = "profile_image_url", length = 500)
    private String profileImageUrl;

    @Column(name = "total_listening_seconds", nullable = false) // 칼럼 만듬
    @ColumnDefault("0") // 기본값은 0
    private long totalListeningSeconds = 0L; // 자바에서 0으로 설정


    // 초기화
    public Member(String email, String nickname,
                  String currentTheme, String pw, String name) {
        this.email = email;
        this.nickname = nickname;
        this.currentTheme = currentTheme;
        this.pw = pw;
        this.name = name;
    }


    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public void changeTheme(String currentTheme) {
        this.currentTheme = currentTheme; // 레트로 테마
    }
}