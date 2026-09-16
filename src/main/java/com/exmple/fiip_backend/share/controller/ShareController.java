package com.exmple.fiip_backend.share.controller;

import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.share.dto.ShareDto;
import com.exmple.fiip_backend.share.dto.ShareReq;
import com.exmple.fiip_backend.share.service.ShareService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/share")
public class ShareController {

    private final ShareService shareService;

    public ShareController(ShareService shareService) {
        this.shareService = shareService;
    }

    @PostMapping("/link")
    public ShareDto createLink(@RequestBody ShareReq req) {
        return shareService.createLink(req);
    }

    // 토큰 기반 조회 API 추가
    @GetMapping("/{token}")
    public List<SongDto> getSharedPlaylist(@PathVariable String token) {
        return shareService.getPlaylistByToken(token);
    }
}