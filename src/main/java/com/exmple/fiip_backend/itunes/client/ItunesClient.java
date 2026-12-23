package com.exmple.fiip_backend.itunes.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@Component // spring 관리 객체
public class ItunesClient {

    private static final String BASE_URL = "https://itunes.apple.com"; // 요청을 보낼 주소
    private static final String COUNTRY = "US";
    private static final int MAX_LIMIT = 50; // 곡 개수를 50개로

    private final RestClient restClient; // 외부 서버에 HTTP요청을 보내고 응답을 받아옴ㅁ
    private final JsonMapper jsonMapper; // JOSN데이터와 java객체를 서로 변환하는 객체

    public ItunesClient(JsonMapper jsonMapper) {
        this.restClient = RestClient.create(BASE_URL);
        this.jsonMapper = jsonMapper;
    }

    // 검색어가 정상적으로 들왔는지 검사
    public List<ItunesSearchResponse.ItunesTrack> searchSongs(String keyword, int limit) {
        // 만약 키워드가 없거나, 공백이 있을때
        if (keyword == null || keyword.isBlank()) {
            return List.of(); // 빈 리스트 반환
        }


        int safeLimit = Math.max(1, Math.min(limit, MAX_LIMIT)); // 검색 개수를 제한

        String body = restClient.get()
                // 애플에 요청할 url조립
                .uri(uriBuilder -> uriBuilder
                        .path("/search") // 검색 경로
                        .queryParam("term", keyword)// 검색어
                        .queryParam("media", "music") // 음악 컨텐치
                        .queryParam("entity", "song")// 음악 컨텐츠
                        .queryParam("country", COUNTRY) // 검색국가
                        .queryParam("limit", safeLimit) // 검색개수
                        .build()) //요청 주소 완성
                .retrieve()
                .body(String.class);

        // 바디가 비어있거나, 빈 공백이면
        if (body == null || body.isBlank()) {
            return List.of(); // 빈리스트
        }

        // json
        ItunesSearchResponse response = jsonMapper.readValue(body, ItunesSearchResponse.class); // json java 객체로 반환
        //노래 목록이 없으면
        if (response.results() == null) {
            return List.of(); // 빈거 반환
        }

        return response.results().stream() // 노래 목록을 처리할 줄비
                .filter(track -> track.previewUrl() != null && !track.previewUrl().isBlank()) // 미리듣기 즈소가 존재 하고, 공백이 아니면
                .toList(); // 리스트로 모아서 반환
    }
}
