package com.exmple.fiip_backend.playlist.controller;

import com.exmple.fiip_backend.playlist.dto.AiPlaylistDto;
import com.exmple.fiip_backend.playlist.dto.AiReq;
import com.exmple.fiip_backend.playlist.service.AiPlaylistService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/playlist")
public class AiPlaylistController {

    private final AiPlaylistService aiPlaylistService;

    public AiPlaylistController(AiPlaylistService aiPlaylistService) {
        this.aiPlaylistService = aiPlaylistService;
    }

    // [트리거] 사용자가 AI 기반 음악 취향 선택을 누를 때
    @PostMapping("/ai")
    public AiPlaylistDto createAiPlaylist(@RequestBody AiReq req) {
        // [선행조건] 로그인 여부 검증 (인터셉터/시큐리티 적용 구간)
        if (req.getUserId() == null) {
            throw new IllegalArgumentException("로그인이 필요합니다.");
        }
        return aiPlaylistService.generateAiPlaylist(req);
    }
}