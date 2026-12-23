package com.exmple.fiip_backend.playlist.controller;

import com.exmple.fiip_backend.playlist.dto.PlaylistCard;
import com.exmple.fiip_backend.playlist.repository.PlaylistRepo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(name = "플레이리스트")
@RestController
@RequiredArgsConstructor
public class PlaylistExploreController {
    private final PlaylistRepo playlistRepo;

    @Operation(summary = "공개 플레이리스트 최신순 조회",
            description = "최신순(latest)만 지원합니다. page는 0부터, size는 1~50입니다. 결과가 없으면 빈 배열을 반환합니다.")
    @GetMapping("/api/playlists")
    public List<PlaylistCard> getLatestPlaylists(
            @RequestParam(defaultValue = "latest") String sort,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        if (!"latest".equals(sort) || page < 0 || size < 1 || size > 50 || (long) page * size > Integer.MAX_VALUE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "sort=latest, page >= 0, size=1~50으로 요청해 주세요.");
        }
        return playlistRepo.findLatestPublic(PageRequest.of(page, size));
    }
}
