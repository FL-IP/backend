package com.exmple.fiip_backend.playlist.service;

import com.exmple.fiip_backend.playlist.dto.AiPlaylistDto;
import com.exmple.fiip_backend.playlist.dto.AiReq;
import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.playlist.entity.Playlist;
import com.exmple.fiip_backend.playlist.repository.PlaylistRepo;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class AiPlaylistService {

    private final PlaylistRepo playlistRepo;
    private static final int FREE_USER_LIMIT = 3; // 무료 회원 일단 하루 3회 제한

    public AiPlaylistService(PlaylistRepo playlistRepo) {
        this.playlistRepo = playlistRepo;
    }

    public AiPlaylistDto generateAiPlaylist(AiReq req) {
        // [예외/제한사항] 많이 이용하려면 돈을 내야 함 (무료 이용 횟수 초과 체크)
        if (!req.isPremium()) {
            long usageCount = playlistRepo.countByUserId(req.getUserId());
            if (usageCount >= FREE_USER_LIMIT) {
                throw new IllegalStateException("무료 AI 플레이리스트 생성 횟수를 초과했습니다. 결제가 필요합니다.");
            }
        }

        // [동작 1] AI 취향 분석 및 유사 곡 추천 (Mock 데이터 연동)
        List<SongDto> recommendedSongs = Arrays.asList(
                new SongDto(101L, "AI Recommended Song 1", "AI Artist", "https://example.com/ai1.mp3"),
                new SongDto(102L, "AI Recommended Song 2", "AI Artist", "https://example.com/ai2.mp3")
        );

        List<Long> songIds = recommendedSongs.stream().map(SongDto::getId).toList();

        // [동작 2] 생성된 추천곡으로 플레이리스트 저장
        Playlist savedPlaylist = playlistRepo.save(
                new Playlist(req.getUserId(), "AI 맞춤 취향 추천 리스트", songIds)
        );

        // [동작 3] 공유 링크 생성
        String shareUrl = "http://localhost:8080/api/share/" + UUID.randomUUID().toString().substring(0, 8);

        return new AiPlaylistDto(savedPlaylist.getId(), savedPlaylist.getTitle(), recommendedSongs, shareUrl);
    }
}