package com.exmple.fiip_backend.auth.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.auth.dto.LoginRequest;
import com.exmple.fiip_backend.auth.service.AuthService;
import com.exmple.fiip_backend.auth.service.LoginException;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.auth.dto.LoginResponse;
import com.exmple.fiip_backend.user.service.MemberService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.web.bind.annotation.*;

// API요청을 받는 컨트롤러로 등록
@Tag(name = "인증", description = "로그인 / 로그아웃 API")
@RestController
//이 컨트롤러의 주소 등록
@RequestMapping("/auth")
public class AuthController {

    // 실제 로그인 처리를 담당하는 서비스
    //AuthService를 사용하기 위해
    private final AuthService authService;
    private final MemberService memberService;

    // 생성자
    public AuthController(AuthService authService, MemberService memberService) {
        this.authService = authService;
        this.memberService = memberService;
    }

    //post방식으로 /login요청 받기
    @Operation(summary = "로그인", description = "이메일과 비밀번호로 로그인하고 토큰을 발급받습니다.")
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

    @Operation(summary = "로그아웃", description = "Authorization 헤더의 Bearer 토큰으로 로그아웃합니다. 성공 시 204를 반환합니다.")
    @PostMapping("/logout") // logout메서드를 실행
    public ResponseEntity<Void> logout( // ResponseEntity : http응답을 받는 타입 , vode는 비운다는뜻
            @RequestHeader // 헤더 값을 읽어서 authorization에 넣어줌
                    (value = "Authorization", required = false) String authorization
    ) {
        // 헤더가 없거나 값이 Bearer로 시작하지 않으면
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new LoginException("유효하지 않은 토큰입니다. ");
        }

        String token = authorization.substring("Bearer ".length()); // berer을 떼고 abc123만 톸ㄴ에 담는다
        authService.logout(token); // 토큰을 넘긴다

        return ResponseEntity.noContent().build(); // 로그인 성공 응답을 보내는 줄
    }


}