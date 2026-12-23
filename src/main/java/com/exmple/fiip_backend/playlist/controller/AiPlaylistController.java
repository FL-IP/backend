package com.exmple.fiip_backend.playlist.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.playlist.dto.AiPlaylistDto;
import com.exmple.fiip_backend.playlist.dto.AiReq;
import com.exmple.fiip_backend.playlist.service.AiPlaylistService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Tag(name = "플레이리스트", description = "플레이리스트 생성 API")
@RestController
@RequestMapping("/api/playlist")
public class AiPlaylistController {

    private final AiPlaylistService aiPlaylistService;

    public AiPlaylistController(AiPlaylistService aiPlaylistService) {
        this.aiPlaylistService = aiPlaylistService;
    }

    // [트리거] 사용자가 AI 기반 음악 취향 선택을 누를 때
    @Operation(summary = "AI 플레이리스트 생성", description = "AI 기반으로 음악 취향에 맞는 플레이리스트를 생성합니다. userId가 없으면 오류가 납니다.")
    @PostMapping("/ai")
    public AiPlaylistDto createAiPlaylist(
            @RequestBody AiReq req,
            @CurrentSecurityContext(expression = "authentication.details") Long memberId) {
        // [선행조건] 로그인 여부 검증 (인터셉터/시큐리티 적용 구간)
        if (req.getUserId() == null) {
            throw new IllegalArgumentException("로그인이 필요합니다.");
        }
        if (req.isPublicPlaylist() && !req.getUserId().equals(memberId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "본인의 플레이리스트만 공개할 수 있습니다.");
        }
        return aiPlaylistService.generateAiPlaylist(req);
    }
}