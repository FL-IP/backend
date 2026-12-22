package com.exmple.fiip_backend.itunes.controller;

import com.exmple.fiip_backend.itunes.dto.ItunesSongDto;
import com.exmple.fiip_backend.itunes.service.ItunesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@Tag(name = "iTunes", description = "iTunes 곡 검색 API") // 스웨가
@RestController // 이 클래스가 API요청을 받고 데이터를 반환하는 컨트롤러
@RequestMapping("/api/itunes") // 공통 주소
public class ItunesController {

    private final ItunesService itunesService; // 아이툰즈 서비스를 담을 필드

    public ItunesController(ItunesService itunesService) {
        this.itunesService = itunesService;
    }

    @Operation(summary = "곡 검색", description = "검색어로 iTunes에서 30초 미리듣기가 있는 곡 목록을 가져옵니다.")
    @GetMapping("/search") // get 검색 요청
    public List<ItunesSongDto> searchSongs(
            @RequestParam // url에서 검색어 가저오기 ex /api/itunes/search?keyword=아이유&limit=5
            String keyword, // 검색어 받기
            @RequestParam(defaultValue = "10") int limit) { // 검색 개수 받기
        return itunesService.searchSongs(keyword, limit); // 키워드, 시간 반환
    }
}
