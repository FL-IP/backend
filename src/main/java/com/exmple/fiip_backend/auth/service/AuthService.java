package com.exmple.fiip_backend.auth.service;

import com.exmple.fiip_backend.auth.dto.LoginRequest;
import com.exmple.fiip_backend.auth.dto.LoginResponse;
import com.exmple.fiip_backend.auth.entity.RevokedToken;
import com.exmple.fiip_backend.auth.jwt.JwtTokenProvider;
import com.exmple.fiip_backend.auth.repository.RevokedTokenRepository;
import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

//실제 로그인 판단
@Service
@RequiredArgsConstructor
public class AuthService {

    //회원 이메일을 DB에서 찾음
    private final MemberRepository memberRepository;
    //입력한 비번 = 비번
    private final PasswordEncoder passwordEncoder;
    //jvt생성기를 사용할 수 있도록 저장
    private final JwtTokenProvider jwtTokenProvider;
    // RevokedTokenRepository 메서드를 쓸 수 있게 저장
    private final RevokedTokenRepository revokedTokenRepository;

    public LoginResponse login(LoginRequest request) {

        // 입력한 이메일로 DB에서 회원찾기
        Optional<Member> result = memberRepository.findByEmail(request.getEmail());

        // result안에 회원이 없는지 확인
        if(result.isEmpty()) {
            throw new LoginException("이메일 또는 비밀번호가 틀렸습니다");
        }

        // result 안에 있는 회원 정보를 꺼내서 member에 저장
        Member member = result.get();

        //입력한 비번과 암호화 비빌번호 비교
        boolean passwordMatches = passwordEncoder.matches(
                request.getPw(),
                member.getPw()
        );

        // 위에 만약 다르면
        if(!passwordMatches) {
            throw new LoginException("이메일 또는 비밀번호가 틀렸습니다");
        }

        //로그인에 성공한 회원의 이메일 가저 오기
        String email = member.getEmail();

        // 이메일을 이용해 JWT를 만들고 저장
        String accessToken = jwtTokenProvider.createToken(email, member.getId());


        // LoginResponse에 넣기
        LoginResponse loginResponse = new LoginResponse(accessToken);

        // 반환
        return loginResponse;


    }

    //
    public void logout(String token) {
        Claims claims; // JWT에서 꺼낸 정보를 담을 변수
        try {
            claims = jwtTokenProvider.getVerifiedClanims(token); // jwt를 검사하고 성공하면담는다
        } catch (JwtException | IllegalArgumentException e) {
            throw new LoginException("유효하지 않은 토큰입니다"); // 토큰만료, 서명x or 빈 값이 들어왔을때
        }

        String tokenId = claims.getId(); // 토큰id를 담는다
        Date expiresAt = claims.getExpiration(); // 발급할 때 넣어 둔 시간

        // id x, id가 빈 문자, 만료 시간이 없으면
        if (tokenId == null || tokenId.isBlank() || expiresAt == null) {
            throw new LoginException("다시 로그인 해 주세ㅇ");
        }




        RevokedToken record = new RevokedToken(tokenId, expiresAt.toInstant()); // 페기 기록 객체
        revokedTokenRepository.save(record); // 저장
    }

}