package com.exmple.fiip_backend.player.controller;


import com.exmple.fiip_backend.player.service.PlayerThemeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 컨트롤러 : 프론트가 보낸 요청을 받아서, 필요한 값을 서비스에 넘기고, 결과를 표시

@RestController // 이 클래스를 API요청을 받는 컨트롤러
@RequestMapping("/api/player") // 이 컨트롤러의 공통 주소
@RequiredArgsConstructor // playerThemeService을 받는 생성자를 만듬
public class PlayerThemeController {

//    public PlayerThemeController(PlayerThemeService playerThemeService) {
//        this.playerThemeService = playerThemeService;
//    }

    private final PlayerThemeService playerThemeService; // 서비스 객체를 담아둘 공간


    // PATCH : 이미 있는 데이터의 일부를 바꾸는 요청

    @PatchMapping("/theme") // PATCH요청이 /theme로 오면 아레 메서드 실행
    public ThemeRespone changeTheme(
            // 현재 로그인한 사용자의 정보를 넣는다
            @AuthenticationPrincipal String email, // 프론트가 보낸 JWT를 검증, 인증된 이메일을 넣어준다
            @RequestBody ThemeRequest request // 어떤 테마로 바꿀지 받는다
    ) {
        String savedTheme = playerThemeService.changeTheme(email, request.currentTheme); // 받은걸 넣음

        return new ThemeRespone(savedTheme); // 돌려준다
    }


    // 프론트에서 들어온 값을 받는다
    public record ThemeRequest(String currentTheme) {

    }

    // 돌려줄 값을 받는다ㅏ
    public record ThemeRespone(String currentTheme) {

    }

}
