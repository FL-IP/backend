package com.exmple.fiip_backend.itunes.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true) // 선언하지 않은 JSon은 무시
// 전체 검색 응답을 담음
public record ItunesSearchResponse(
        int resultCount, // 검색 결과 개수
        List<ItunesTrack> results // 검색된 노래 목록
) {

    @JsonIgnoreProperties(ignoreUnknown = true) // 선언하지 않은 JSon은 무시
    public record ItunesTrack( // 노래 한 곡의 정보를 담음
            Long trackId, // 노래 고유 번호
            String trackName, // 노래 재목
            String artistName, // 가수 이름
            String collectionName, // 엘범 이름
            String previewUrl, // 미리듣기 주소
            String artworkUrl100, // 앨범 이미지 주소
            String primaryGenreName, // 대표 장르
            Long trackTimeMillis // 노래 전체 길이
    ) {
    }
}
