package com.exmple.fiip_backend.auth.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;


//JWT토큰을 만들고 검사
@Component // 객체생성을 안 해도 됨
public class JwtTokenProvider {
    private final SecretKey key; // jwt를 만들고 위조 여부를 확인할 비밀키
    private final long expiration; // jwt가 언제까지 유효한지 나타내는 시간

    public JwtTokenProvider(
            // @Value - 스프링 설정값을 가저옴(jwt.expiration=3600000 이런거)
            @Value("${jwt.secret}") String secret, // 등록한 비빌키가 secret
            @Value("${jwt.expiration}") long expiration // 등록한 비밀키가 expiration
    ) {


        // JWT비밀키 문자열을 바이트 배열로 바꿈
        // 문자열 -> byte
        byte[] keyBytes =
                Decoders.BASE64 //Base64 문자열을 변환하는 도구
                        .decode(secret); // 암호화 계산용 바이트로 변환

        // 바이트 배열을 JWT 서명에 사용할 수 있는 SecretKey 객체로 만듬
        SecretKey createdKey = Keys.hmacShaKeyFor(keyBytes);

        this.key = createdKey;
        this.expiration = expiration;
    }

    //회원 이메일을 받아서 JWT문자열을 만들어 반환
    public String createToken(String email, Long memberId) { // 이메일 받기

        Date createdAt = new Date(); // 시간을 가저와 저장

        long expirationTime = createdAt.getTime() // 현제 시간을 밀리초로
                + expiration; // 설정한 유효시간

        Date expiresAt = new Date(expirationTime); // 개산한 밀리초 시간을 Date형태로 변환

        String token = Jwts.builder() // jwt토큰 만들기
                .subject(email) // 이메일로 주인
                .claim("memberId", memberId) // JWT안에 회원의 DB번호 넣깆
                .id(UUID.randomUUID().toString()) // 누구의 토큰인지, 발급한 토큰 중 어느 것인지
                .issuedAt(createdAt) // 언제 생성
                .expiration(expiresAt) // 언제 만료
                .signWith(key) // jwt에 서명(진짜인지 가짜인지 확인)
                .compact(); // JWT 문자열로 완성

        return token; // 호출한 곳에 돌려줌
    }


    public boolean validateToken(String token) { //검사할 Jvt를 받음

        // 시도
        try {
            Jwts.parser() // 검사할 도구
                    .verifyWith(key) // key로 서명 검사
                    .build() // 검사 도구
                    .parseSignedClaims(token); // 검사

            return true; // 맏으면 true
        } catch (JwtException | IllegalArgumentException e) { // 가짜면 false
            return false;
        }
    }


    public String getEmail(String token) {
        return getVerifiedClanims(token) // 검증에 쓸 키를 설정, 서명, 만료 시간 확인
                .getSubject(); //Claims를 꺼냄

    }

    public Claims getVerifiedClanims(String  token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}