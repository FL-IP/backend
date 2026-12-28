package com.exmple.fiip_backend.share.service;

import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.playlist.entity.Playlist;
import com.exmple.fiip_backend.playlist.entity.Song;
import com.exmple.fiip_backend.playlist.repository.PlaylistRepo;
import com.exmple.fiip_backend.playlist.repository.SongRepo;
import com.exmple.fiip_backend.share.dto.ShareDto;
import com.exmple.fiip_backend.share.dto.ShareReq;
import com.exmple.fiip_backend.share.entity.Share;
import com.exmple.fiip_backend.share.repository.ShareRepo;
import com.exmple.fiip_backend.user.domain.SharedPlaylist;
import com.exmple.fiip_backend.user.repository.SharedPlaylistRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ShareService {

    private final ShareRepo shareRepo;
    private final PlaylistRepo playlistRepo;
    private final SongRepo songRepo;
    private final SharedPlaylistRepository sharedPlaylistRepository;
    private static final String BASE_URL = "http://localhost:8080/api/share/";

    public ShareService(ShareRepo shareRepo,
                        PlaylistRepo playlistRepo,
                        SongRepo songRepo,
                        SharedPlaylistRepository sharedPlaylistRepository) {
        this.shareRepo = shareRepo;
        this.playlistRepo = playlistRepo;
        this.songRepo = songRepo;
        this.sharedPlaylistRepository = sharedPlaylistRepository;
    }

    public ShareDto createLink(ShareReq req) {
        if (req.getPlaylistId() == null) {
            throw new IllegalArgumentException("플레이리스트 ID가 필요합니다.");
        }

        Share share = shareRepo.findByPlaylistId(req.getPlaylistId())
                .orElseGet(() -> {
                    String token = UUID.randomUUID().toString().substring(0, 8);
                    return shareRepo.save(new Share(req.getPlaylistId(), token));
                });

        return new ShareDto(BASE_URL + share.getShareToken(), share.getShareToken());
    }

    public ShareDto createLink(Long memberId,ShareReq req) {
        ShareDto link = createLink(req);

        // 이미 공유한 기록이 있는지 확인
        if (!sharedPlaylistRepository.existsByMemberIdAndPlaylistId(
                memberId, req.getPlaylistId())) {

            // 공유한 기록이 없으면 저장
            sharedPlaylistRepository.save(
                    new SharedPlaylist(memberId, req.getPlaylistId())
            );
        }

        return link;
    }

    @Transactional(readOnly = true)
    public List<SongDto> getPlaylistByToken(String token) {
        Share share = shareRepo.findByShareToken(token)
                .orElseThrow(() -> new IllegalArgumentException("유효하지 않은 공유 토큰입니다."));

        Playlist playlist = playlistRepo.findById(share.getPlaylistId())
                .orElseThrow(() -> new IllegalArgumentException("플레이리스트를 찾을 수 없습니다."));

        List<Song> songs = songRepo.findAllById(playlist.getSongIds());
        return songs.stream()
                .map(s -> new SongDto(s.getId(), s.getTitle(), s.getArtist(), s.getAudioUrl()))
                .toList();
    }
}
