package com.exmple.fiip_backend.share.controller;

import com.exmple.fiip_backend.share.dto.CardDto;
import com.exmple.fiip_backend.share.dto.CardReq;
import com.exmple.fiip_backend.share.service.CardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/share")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    // 트리거: 레트로 컨셉 공유 카드 이미지 생성 요청
    @PostMapping("/card")
    public CardDto createCard(@RequestBody CardReq req) {
        return cardService.createCardImage(req);
    }
}