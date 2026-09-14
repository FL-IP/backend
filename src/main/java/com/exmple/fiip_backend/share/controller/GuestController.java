package com.exmple.fiip_backend.share.controller;

import com.exmple.fiip_backend.share.dto.GuestDto;
import com.exmple.fiip_backend.share.dto.GuestReq;
import com.exmple.fiip_backend.share.service.GuestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/share/guest")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    // 비회원 공유 링크 생성 (POST)
    @PostMapping("/link")
    public GuestDto createGuestLink(@RequestBody GuestReq req) {
        return guestService.createGuestLink(req);
    }

    // 비회원이 로그인 없이 링크를 통해 접근할 때 (GET)
    // Spring Security 설정 시 이 엔드포인트(/api/share/guest/*)는 permitAll()로 열어두어야 함
    @GetMapping("/{token}")
    public Long getGuestPlaylist(@PathVariable String token) {
        return guestService.getPlaylistIdByToken(token);
    }
}