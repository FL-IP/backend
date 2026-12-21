package com.exmple.fiip_backend.auth.jwt;

import com.exmple.fiip_backend.auth.repository.RevokedTokenRepository;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import io.jsonwebtoken.Claims;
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

    private final RevokedTokenRepository revokedTokenRepository; // 객체를 담을 필드선언

    private final MemberRepository memberRepository; // DB를 조회할 때 ㅏ용할 저장소

    //생성자
    public JwtAuthenticationFilter(
            JwtTokenProvider jwtTokenProvider,
            RevokedTokenRepository revokedTokenRepository,
            MemberRepository memberRepository
    ) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.revokedTokenRepository = revokedTokenRepository;
        this.memberRepository = memberRepository;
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
            Claims claims = jwtTokenProvider.getVerifiedClanims(token); // 토큰을 검증, 그 안의 정보 담기
            String email = claims.getSubject(); // 이메일만
            String tokenId = claims.getId(); // 고유 ID를 꺼내서 token에 담는다
            Long memberId = claims.get("memberId", Long.class); // JWT에서 회원 번호를 꺼냄

            // 만약 이메일이 없거나, 공백이 없다면 && 토큰아이디가 없거나 비어 있거나, 번호와 이메일이 같은지확인 패기 기록이 없ㄷ면
            if (email!=null && !email.isBlank() && memberId != null && memberRepository.existsByIdAndEmail(memberId, email) && tokenId != null && !tokenId.isBlank() && !revokedTokenRepository.existsById(tokenId)) {
                // 인증 정보 객체 만들기
                UsernamePasswordAuthenticationToken authenticationFilter =
                        UsernamePasswordAuthenticationToken.authenticated(email, null, List.of());
                authenticationFilter.setDetails(memberId); // 회원 번호를 인증 정보에 같이 담아 둔다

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
