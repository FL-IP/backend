package com.exmple.fiip_backend.user.service;

import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.dto.SignupRequest;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor // 비즈니스 로직을 처리하는 클래스
public class MemberService {

    private final MemberRepository memberRepository; // 회원조회, 저장
    private final PasswordEncoder passwordEncoder; // 암호화

    // 회원가입 요청을 받아 처리
    public MemberResponse signup(SignupRequest request) {
        validate(request); // 중복 검사

        //중복
        if (memberRepository.findByEmail(request.email()).isPresent()) {
            throw new DuplicateMemberException("이미 사용 중인 이메일입니다.");
        }

        // 회원가입 요청값으로 객체 만듬
        Member member = new Member(
                request.email(),
                request.nickname(),
                request.currentTheme(),
                passwordEncoder.encode(request.pw()),
                request.name()
        );
        return MemberResponse.from(memberRepository.save(member));
        //memberReponse 객체를 반환
    }


    // 회원 삭제
    public void deletMember(Long memberId) {
        memberRepository.deleteById(memberId);
    }

    // 회원가입 필수값이 비어있는지
    private void validate(SignupRequest request) {
        if (request == null
                || !StringUtils.hasText(request.email())
                || !StringUtils.hasText(request.pw())
                || !StringUtils.hasText(request.name())) {

            throw new InvalidSignupException("loginId, email, pw, name은 필수입니다.");
        }
    }
}