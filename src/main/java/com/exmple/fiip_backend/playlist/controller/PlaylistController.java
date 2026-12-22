package com.exmple.fiip_backend.playlist.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.playlist.dto.TagReq;
import com.exmple.fiip_backend.playlist.service.PlaylistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.List;

@Tag(name = "플레이리스트", description = "플레이리스트 생성 API")
@RestController
@RequestMapping("/api/playlist")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    // 트리거: 태그 기반 음악 취향 선택 시 실행되는 API
    @Operation(summary = "태그 기반 노래 추천", description = "선택한 음악 취향 태그를 바탕으로 랜덤 노래 목록을 반환합니다.")
    @PostMapping("/tags")
    public List<SongDto> getSongsByTags(@RequestBody TagReq req) {
        return playlistService.getRandomSongs(req);
    }
}