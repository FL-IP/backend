package com.exmple.fiip_backend.share.service;

import com.exmple.fiip_backend.share.dto.GuestDto;
import com.exmple.fiip_backend.share.dto.GuestReq;
import com.exmple.fiip_backend.share.entity.GuestShare;
import com.exmple.fiip_backend.share.repository.GuestRepo;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GuestService {

    private final GuestRepo guestRepo;
    private static final String GUEST_BASE_URL = "http://localhost:8080/api/share/guest/";

    public GuestService(GuestRepo guestRepo) {
        this.guestRepo = guestRepo;
    }

    // 비회원용 공유 링크 생성
    public GuestDto createGuestLink(GuestReq req) {
        if (req.getPlaylistId() == null) {
            throw new IllegalArgumentException("플레이리스트 ID가 필요합니다.");
        }

        GuestShare guestShare = guestRepo.findByPlaylistId(req.getPlaylistId())
                .orElseGet(() -> {
                    String token = "gst_" + UUID.randomUUID().toString().substring(0, 8);
                    return guestRepo.save(new GuestShare(req.getPlaylistId(), token));
                });

        String guestUrl = GUEST_BASE_URL + guestShare.getGuestToken();
        return new GuestDto(guestUrl, guestShare.getGuestToken(), guestShare.getPlaylistId());
    }

    // 비회원이 토큰으로 플레이리스트 조회 시 검증
    public Long getPlaylistIdByToken(String token) {
        GuestShare guestShare = guestRepo.findByGuestToken(token)
                .orElseThrow(() -> new IllegalArgumentException("유효하지 않은 비회원 공유 링크입니다."));
        return guestShare.getPlaylistId();
    }
}