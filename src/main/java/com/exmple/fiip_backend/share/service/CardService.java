package com.exmple.fiip_backend.share.service;

import com.exmple.fiip_backend.share.dto.CardDto;
import com.exmple.fiip_backend.share.dto.CardReq;
import com.exmple.fiip_backend.share.entity.Card;
import com.exmple.fiip_backend.share.repository.CardRepo;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

import java.util.Arrays;
import java.util.List;

@Service
public class CardService {

    private final CardRepo cardRepo;
    private static final List<String> ALLOWED_THEMES = Arrays.asList("LP", "CASSETTE", "CD");

    public CardService(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    public CardDto createCardImage(CardReq req) {
        // 테마 검증
        if (!ALLOWED_THEMES.contains(req.getThemeType().toUpperCase())) {
            throw new IllegalArgumentException("지원하지 않는 레트로 테마입니다: " + req.getThemeType());
        }

        String theme = req.getThemeType().toUpperCase();

        // 기존 생성된 카드가 있으면 반환, 없으면 합성 이미지 URL 생성 후 저장
        Card card = cardRepo.findByPlaylistIdAndThemeType(req.getPlaylistId(), theme)
                .orElseGet(() -> {
                    // 프론트엔드 또는 이미지 서버에서 렌더링할 렌더링 URL 생성
                    String generatedImageUrl = "http://localhost:8080/images/cards/" + req.getPlaylistId() + "_" + theme + ".png";
                    return cardRepo.save(new Card(req.getPlaylistId(), theme, generatedImageUrl));
                });

        return new CardDto(card.getId(), card.getPlaylistId(), card.getThemeType(), card.getImageUrl());
    }
}