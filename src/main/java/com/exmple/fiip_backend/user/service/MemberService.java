package com.exmple.fiip_backend.user.service;

import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.dto.SignupRequest;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public MemberResponse signup(SignupRequest request) {
        validate(request);

        if (memberRepository.findByLoginId(request.loginId()).isPresent()) {
            throw new DuplicateMemberException("이미 사용 중인 로그인 아이디입니다.");
        }
        if (memberRepository.findByEmail(request.email()).isPresent()) {
            throw new DuplicateMemberException("이미 사용 중인 이메일입니다.");
        }

        Member member = new Member(
                request.loginId(),
                request.email(),
                request.nickname(),
                request.currentTheme(),
                request.pw(),
                request.name()
        );
        return MemberResponse.from(memberRepository.save(member));
    }

    private void validate(SignupRequest request) {
        if (request == null
                || isBlank(request.loginId())
                || isBlank(request.email())
                || isBlank(request.pw())
                || isBlank(request.name())) {
            throw new InvalidSignupException("loginId, email, pw, name은 필수입니다.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
