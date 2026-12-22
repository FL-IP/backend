package com.exmple.fiip_backend.share.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.share.dto.GuestDto;
import com.exmple.fiip_backend.share.dto.GuestReq;
import com.exmple.fiip_backend.share.service.GuestService;
import org.springframework.web.bind.annotation.*;

@Tag(name = "비회원 공유", description = "로그인 없이 쓰는 공유 API")
@RestController
@RequestMapping("/api/share/guest")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    // 비회원 공유 링크 생성 (POST)
    @Operation(summary = "비회원 공유 링크 생성", description = "비회원용 플레이리스트 공유 링크를 생성합니다.")
    @PostMapping("/link")
    public GuestDto createGuestLink(@RequestBody GuestReq req) {
        return guestService.createGuestLink(req);
    }

    // 비회원이 로그인 없이 링크를 통해 접근할 때 (GET)
    // Spring Security 설정 시 이 엔드포인트(/api/share/guest/*)는 permitAll()로 열어두어야 함
    @Operation(summary = "비회원 공유 플레이리스트 조회", description = "로그인 없이 공유 토큰으로 플레이리스트 ID를 조회합니다.")
    @GetMapping("/{token}")
    public Long getGuestPlaylist(@PathVariable String token) {
        return guestService.getPlaylistIdByToken(token);
    }
}