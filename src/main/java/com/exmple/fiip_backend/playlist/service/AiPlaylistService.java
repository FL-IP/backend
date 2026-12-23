package com.exmple.fiip_backend.playlist.service;

import com.exmple.fiip_backend.itunes.service.ItunesService;
import com.exmple.fiip_backend.playlist.dto.AiPlaylistDto;
import com.exmple.fiip_backend.playlist.dto.AiReq;
import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.playlist.entity.Playlist;
import com.exmple.fiip_backend.playlist.entity.Song;
import com.exmple.fiip_backend.playlist.repository.PlaylistRepo;
import com.exmple.fiip_backend.playlist.repository.SongRepo;
import com.exmple.fiip_backend.share.dto.ShareReq;
import com.exmple.fiip_backend.share.service.ShareService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AiPlaylistService {

    private final PlaylistRepo playlistRepo;
    private final SongRepo songRepo;
    private final ShareService shareService;
    private final ItunesService itunesService;
    private static final int FREE_USER_LIMIT = 3;

    public AiPlaylistService(PlaylistRepo playlistRepo, SongRepo songRepo, ShareService shareService, ItunesService itunesService) {
        this.playlistRepo = playlistRepo;
        this.songRepo = songRepo;
        this.shareService = shareService;
        this.itunesService = itunesService;
    }

    public AiPlaylistDto generateAiPlaylist(AiReq req) {
        // 오늘의 무료 AI 생성 횟수 체크 (당일 00:00:00 이후 기준)
        if (!req.isPremium()) {
            LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
            long usageCount = playlistRepo.countByUserIdAndCreatedAtGreaterThanEqual(req.getUserId(), startOfDay);
            if (usageCount >= FREE_USER_LIMIT) {
                throw new IllegalStateException("오늘의 무료 AI 플레이리스트 생성 횟수를 초과했습니다.");
            }
        }

        // favoriteGenres 반영 및 DB 연동
        List<Song> recommendedSongs;
        if (req.getFavoriteGenres() != null && !req.getFavoriteGenres().isEmpty()) {
            recommendedSongs = itunesService.findOrSaveByGenres(req.getFavoriteGenres(), 5);
            if (recommendedSongs.isEmpty()) {
                recommendedSongs = songRepo.findRandomByGenres(req.getFavoriteGenres(), 5);
            }
        } else {
            recommendedSongs = songRepo.findAll().stream().limit(5).toList();
        }

        List<Long> songIds = recommendedSongs.stream().map(Song::getId).toList();

        // 플레이리스트 저장
        Playlist playlist = new Playlist(req.getUserId(), "AI 맞춤 취향 추천 리스트", songIds);
        if (req.isPublicPlaylist()) {
            String coverUrl = recommendedSongs.stream()
                    .map(Song::getArtworkUrl)
                    .filter(url -> url != null && !url.isBlank())
                    .findFirst().orElse(null);
            playlist.publish(coverUrl);
        }
        Playlist savedPlaylist = playlistRepo.save(playlist);

        // ShareService를 활용해 실제 DB에 저장되는 공유 URL 생성
        ShareReq shareReq = new ShareReq();
        shareReq.setPlaylistId(savedPlaylist.getId());
        String shareUrl = shareService.createLink(shareReq).getShareUrl();

        List<SongDto> songDtos = recommendedSongs.stream()
                .map(s -> new SongDto(s.getId(), s.getTitle(), s.getArtist(), s.getAudioUrl()))
                .toList();

        return new AiPlaylistDto(savedPlaylist.getId(), savedPlaylist.getTitle(), songDtos, shareUrl);
    }
}