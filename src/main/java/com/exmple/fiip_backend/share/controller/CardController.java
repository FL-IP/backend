package com.exmple.fiip_backend.share.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.share.dto.CardDto;
import com.exmple.fiip_backend.share.dto.CardReq;
import com.exmple.fiip_backend.share.service.CardService;
import org.springframework.web.bind.annotation.*;

@Tag(name = "공유", description = "플레이리스트 공유 링크 / 공유 카드 API")
@RestController
@RequestMapping("/api/share")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    // 트리거: 레트로 컨셉 공유 카드 이미지 생성 요청
    @Operation(summary = "공유 카드 생성", description = "레트로 컨셉의 공유 카드 이미지를 생성합니다.")
    @PostMapping("/card")
    public CardDto createCard(@RequestBody CardReq req) {
        return cardService.createCardImage(req);
    }
}