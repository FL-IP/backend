package com.exmple.fiip_backend.share.service;

import com.exmple.fiip_backend.share.dto.ShareDto;
import com.exmple.fiip_backend.share.dto.ShareReq;
import com.exmple.fiip_backend.share.entity.Share;
import com.exmple.fiip_backend.share.repository.ShareRepo;
import org.springframework.stereotype.Service;

import java.util.UUID;

import java.util.UUID;

@Service
public class ShareService {

    private final ShareRepo shareRepo;
    private static final String BASE_URL = "http://localhost:8080/api/share/";

    public ShareService(ShareRepo shareRepo) {
        this.shareRepo = shareRepo;
    }

    public ShareDto createLink(ShareReq req) {
        if (req.getPlaylistId() == null) {
            throw new IllegalArgumentException("플레이리스트 ID가 필요합니다.");
        }


        // 기존 생성된 고유 토큰이 있으면 재사용, 없으면 고유 UUID 생성
        Share share = shareRepo.findByPlaylistId(req.getPlaylistId())
                .orElseGet(() -> {
                    String token = UUID.randomUUID().toString().substring(0, 8);
                    return shareRepo.save(new Share(req.getPlaylistId(), token));
                });

        String shareUrl = BASE_URL + share.getShareToken();
        return new ShareDto(shareUrl, share.getShareToken());
    }
}