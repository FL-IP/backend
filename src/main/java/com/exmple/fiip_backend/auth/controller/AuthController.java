package com.exmple.fiip_backend.auth.controller;


import com.exmple.fiip_backend.auth.dto.LoginRequest;
import com.exmple.fiip_backend.auth.service.AuthService;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.auth.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// API요청을 받는 컨트롤러로 등록
@RestController
//이 컨트롤러의 주소 등록
@RequestMapping("/auth")
public class AuthController {

    // 실제 로그인 처리를 담당하는 서비스
    //AuthService를 사용하기 위해
    private final AuthService authService;

    // 생성자
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    //post방식으로 /login요청 받기
    @PostMapping("/login")
    // 프론트가 보낸 JSON을 LoginRequest객체로 바꿔줌
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        // @RequestBody : josn데이터를 자바 객체로

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
//
//        // 로그인 성공 결과를 200와 함께 응답
//        ResponseEntity<MemberResponse> httpReponse = ResponseEntity
//                .status(HttpStatus.OK) // 상자에 200 상태 넣기
//                .body(response); // 상자에 회원 정보 넣기
//
//
//
//
//        return httpReponse;
    }
}