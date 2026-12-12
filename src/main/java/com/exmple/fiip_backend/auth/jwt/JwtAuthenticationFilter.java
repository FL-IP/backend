package com.exmple.fiip_backend.auth.jwt;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;


public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // 생성자가 받은 JwttokenPrivider를 필터 안에 저장
    public final JwtTokenProvider jwtTokenProvider;

    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String authorization = request.getHeader("Authorization"); // 요청의 Authorization 헤터를 읽는다 ex) Bearer abc123

        // 헤터가 없거나 Bearer로 시작하지 않으면 요청을 다음 필더로
        if (authorization == null ||! authorization.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorization.substring(7); // 7칸 이후로 beaarer~

        try {
            String email = jwtTokenProvider.getEmail(token);// 이메일 등록
            // 만약 이메일이 없거나, 공백이 없다면
            if (email!=null && !email.isBlank()) {
                // 인증 정보 객체 만들기
                UsernamePasswordAuthenticationToken authenticationFilter =
                        UsernamePasswordAuthenticationToken.authenticated(email, null, List.of());

                SecurityContext context = SecurityContextHolder.createEmptyContext(); // 빈 context객체를 만듬
                context.setAuthentication(authenticationFilter); // 사용자 인증 정보를 넣는다
                SecurityContextHolder.setContext(context); // 등록
            }
        } catch (JwtException | IllegalArgumentException e){
            // 토큰이 만료 or 잘못되었으면 등록 x
        }

        filterChain.doFilter(request, response); // 지금 처리 중인 요청을 다음 필터로 넘긴다
    }
}
