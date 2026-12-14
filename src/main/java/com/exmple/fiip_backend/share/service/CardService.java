package com.exmple.fiip_backend.share.service;

import com.exmple.fiip_backend.share.dto.CardDto;
import com.exmple.fiip_backend.share.dto.CardReq;
import com.exmple.fiip_backend.share.entity.Card;
import com.exmple.fiip_backend.share.repository.CardRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class CardService {

    private final CardRepo cardRepo;
    private static final List<String> ALLOWED_THEMES = Arrays.asList("LP", "CASSETTE", "CD");

    public CardService(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    public CardDto createCardImage(CardReq req) {
        // null 및 공백 검증
        if (req.getThemeType() == null || req.getThemeType().trim().isEmpty()) {
            throw new IllegalArgumentException("테마 타입이 지정되지 않았증니다.");
        }

        String theme = req.getThemeType().toUpperCase();

        if (!ALLOWED_THEMES.contains(theme)) {
            throw new IllegalArgumentException("지원하지 않는 레트로 테마입니다: " + req.getThemeType());
        }

        Card card = cardRepo.findByPlaylistIdAndThemeType(req.getPlaylistId(), theme)
                .orElseGet(() -> {
                    String generatedImageUrl = "http://localhost:8080/images/cards/" + req.getPlaylistId() + "_" + theme + ".png";
                    return cardRepo.save(new Card(req.getPlaylistId(), theme, generatedImageUrl));
                });

        return new CardDto(card.getId(), card.getPlaylistId(), card.getThemeType(), card.getImageUrl());
    }
}