package com.exmple.fiip_backend.share.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.share.dto.ShareDto;
import com.exmple.fiip_backend.share.dto.ShareReq;
import com.exmple.fiip_backend.share.service.ShareService;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "공유", description = "플레이리스트 공유 링크 / 공유 카드 API")
@RestController
@RequestMapping("/api/share")
public class ShareController {

    private final ShareService shareService;

    public ShareController(ShareService shareService) {
        this.shareService = shareService;
    }

    @Operation(summary = "공유 링크 생성", description = "플레이리스트 공유 링크를 생성합니다.")
    @PostMapping("/link")
    public ShareDto createLink(
            @CurrentSecurityContext(expression = "authentication.details")
            Long memberId, @RequestBody ShareReq req) {
        return shareService.createLink(memberId, req);
    }

    // 토큰 기반 조회 API 추가
    @Operation(summary = "공유 플레이리스트 조회", description = "공유 토큰으로 플레이리스트의 노래 목록을 조회합니다.")
    @GetMapping("/{token}")
    public List<SongDto> getSharedPlaylist(@PathVariable String token) {
        return shareService.getPlaylistByToken(token);
    }
}