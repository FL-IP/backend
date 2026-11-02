package com.exmple.fiip_backend.user.controller;

import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.dto.SignupRequest;
import com.exmple.fiip_backend.user.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // json요청과 응답 처리
@RequestMapping("/users") // 기본 주소 설정
@RequiredArgsConstructor // 몰라
public class MemberController {

    //Memberservice를 사용하기 위해
    private final MemberService memberService;

    @PostMapping("/signup") // 주소 설정
    // 두 주소 합하면 /users/signup
    // 회원가입 요청을 받아 처리 -> 201상태로 반환
    public ResponseEntity<MemberResponse> signup(@RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.signup(request));
    }
}