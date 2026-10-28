package com.exmple.fiip_backend.playlist.controller;

import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.playlist.dto.TagReq;
import com.exmple.fiip_backend.playlist.service.PlaylistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.List;

@RestController
@RequestMapping("/api/playlist")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    // 트리거: 태그 기반 음악 취향 선택 시 실행되는 API
    @PostMapping("/tags")
    public List<SongDto> getSongsByTags(@RequestBody TagReq req) {
        return playlistService.getRandomSongs(req);
    }
}