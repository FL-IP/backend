package com.exmple.fiip_backend.playlist.service;

import com.exmple.fiip_backend.playlist.dto.SongDto;
import com.exmple.fiip_backend.playlist.dto.TagReq;
import com.exmple.fiip_backend.playlist.repository.SongRepo;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class PlaylistService {

    private final SongRepo songRepo;

    // 예외/제한사항: 태그 용어 제한
    private static final List<String> ALLOWED_TAGS = Arrays.asList(
            "K-Pop", "Pop", "Jazz", "Lo-Fi", "신나는", "잔잔한", "드라이브", "비오는날"
    );

    public PlaylistService(SongRepo songRepo) {
        this.songRepo = songRepo;
    }

    public List<SongDto> getRandomSongs(TagReq req) {
        // 태그 제한 검증
        for (String tag : req.getTags()) {
            if (!ALLOWED_TAGS.contains(tag)) {
                throw new IllegalArgumentException("허용되지 않은 태그: " + tag);
            }
        }

        // 선택한 태그의 노래를 랜덤으로 가져오기
        return songRepo.findRandomByTags(req.getTags(), 10).stream()
                .map(s -> new SongDto(s.getId(), s.getTitle(), s.getArtist(), s.getAudioUrl()))
                .toList();
    }
}