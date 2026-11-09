package com.exmple.fiip_backend.auth.jwt;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;


@Component // Stirng이 이 클래스를 자동으로 만들어서 관리
public class JwtTokenProvider {
    private final SecretKey key; // jwt를 만들고 위조 여부를 확인할 비밀키
    private final long expiration; // jwt가 언제까지 유효한지 나타내는 시간

    public JwtTokenProvider(
            @Value("${{jwt.secret}") String secret, // 등록한 비빌키가 secret
            @Value("${jwt.expiation}") long expiration // 등록한 비밀키가 expiration
    ) {
        byte[] keyBytes = Decoders.BASE64.decode(secret); //

        SecretKey createdKey = Keys.hmacShaKeyFor(keyBytes);

        this.key = createdKey;
        this.expiration = expiration;
    }
}
