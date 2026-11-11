package com.exmple.fiip_backend.auth.jwt;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;


//JWT토큰을 만들고 검사
@Component // 객체생성을 안 해도 됨
public class JwtTokenProvider {
    private final SecretKey key; // jwt를 만들고 위조 여부를 확인할 비밀키
    private final long expiration; // jwt가 언제까지 유효한지 나타내는 시간

    public JwtTokenProvider(
            // @Value - 스프링 설정값을 가저옴(jwt.expiration=3600000 이런거)
            @Value("${{jwt.secret}") String secret, // 등록한 비빌키가 secret
            @Value("${jwt.expiation}") long expiration // 등록한 비밀키가 expiration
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
}
