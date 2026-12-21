package com.exmple.fiip_backend.user.service;

import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.dto.SignupRequest;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class MemberServiceTest {

    @Autowired
    private MemberService memberService;

    @Autowired
    private MemberRepository memberRepository;

    @BeforeEach
    void cleanDatabase() {
        memberRepository.deleteAll();
    }

    @Test
    void signupSavesMemberAndReturnsId() {
        MemberResponse response = memberService.signup(request("user1@example.com"));

        assertNotNull(response.id());
        assertEquals("닉네임", response.nickname());
        assertEquals("user1@example.com", response.email());
    }

    @Test
    void signupRejectsDuplicateEmail() {
        memberService.signup(request("first@example.com"));

        assertThrows(DuplicateMemberException.class,
                () -> memberService.signup(request("first@example.com")));
    }

    private SignupRequest request(String email) {
        return new SignupRequest(email, "닉네임", "light", "password", "홍길동");
    }
}
