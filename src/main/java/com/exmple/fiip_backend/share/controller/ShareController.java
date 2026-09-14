package com.exmple.fiip_backend.share.controller;

import com.exmple.fiip_backend.share.dto.ShareDto;
import com.exmple.fiip_backend.share.dto.ShareReq;
import com.exmple.fiip_backend.share.service.ShareService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/share")
public class ShareController {

    private final ShareService shareService;

    public ShareController(ShareService shareService) {
        this.shareService = shareService;
    }

    // 트리거: 사용자가 공유 링크 생성 버튼을 눌렀을 때 실행
    @PostMapping("/link")
    public ShareDto createLink(@RequestBody ShareReq req) {
        // 선행조건: 로그인 상태 검증 (인터셉터/시큐리티 적용 가능)
        return shareService.createLink(req);
    }
}