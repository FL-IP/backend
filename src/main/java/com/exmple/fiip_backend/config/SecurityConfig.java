package com.exmple.fiip_backend.config;

import com.exmple.fiip_backend.auth.jwt.JwtAuthenticationFilter;
import com.exmple.fiip_backend.auth.jwt.JwtTokenProvider;
import com.exmple.fiip_backend.auth.repository.RevokedTokenRepository;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.Dictionary;
import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean // Spring이 이 메서드를 실행하게 한다
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http, // 실행될 때 받는거
            @Value("${FRONTEND_ORIGIN:}") String frontendOrigin, // 프론트에 넣는다
            JwtTokenProvider jwtTokenProvider,
            RevokedTokenRepository revokedTokenRepository,
            MemberRepository memberRepository) throws  Exception { //throws  Exception : 예외가 생기면 호출한 쪽으로 전달
        http

                .cors(cors -> cors.configurationSource(
                        request -> {
                            CorsConfiguration config = new CorsConfiguration();

                            // 비어있거나, 공백이 아니면
                            if (!frontendOrigin.isBlank()) {
                                config.setAllowedOrigins(List.of(frontendOrigin)); // 리스트에 프론트 주소 넣기
                            }

                            config.setAllowedMethods(
                                    List.of("GET", "POST", "PUT", "PATCH", "DELETE") // 허용할 요청 방식 설정
                            );

                            config.setAllowedHeaders(
                                    List.of("Content-Type", "Authorization") // 허용할 요청 헤더 설정
                            );

                            return config;
                        }
                ))

                .csrf(csrf -> csrf.disable()) // csrf보호를 끈다
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // 로그인 상테를 저장하거나 세션에서 꺼내지 못하게 함
                // 아래 접근 규치긍ㄹ 위에서부터 적용
                .authorizeHttpRequests(auth -> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR) // 서버가 내부적으로 오류 응답을 만드는 과정 허용
                        .permitAll() // 서버 내부의 오류 처리 허용

                        .requestMatchers(HttpMethod.POST,
                                "/users/signup", "/auth/login") // 회원가입과 로그인 POST 요청 허용
                        .permitAll()// 로그인 안해도 열리게
                        .anyRequest() // 나머지 요청
                        .authenticated() // 인증된 사용자만 허용
                );

        http.addFilterBefore(
                new JwtAuthenticationFilter(jwtTokenProvider, revokedTokenRepository, memberRepository), // 추가할 필터를 만든다
                UsernamePasswordAuthenticationFilter.class // 어디 앞에 넣을지 기준
        );
        return http.build();
    }
}