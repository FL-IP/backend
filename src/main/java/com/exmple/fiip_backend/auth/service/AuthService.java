package com.exmple.fiip_backend.auth.service;

import com.exmple.fiip_backend.auth.dto.LoginRequest;
import com.exmple.fiip_backend.auth.dto.LoginResponse;
import com.exmple.fiip_backend.auth.jwt.JwtTokenProvider;
import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
        String accessToken = jwtTokenProvider.createToken(email);

        // LoginResponse에 넣기
        LoginResponse loginResponse = new LoginResponse(accessToken);

        // 반환
        return loginResponse;


    }

}