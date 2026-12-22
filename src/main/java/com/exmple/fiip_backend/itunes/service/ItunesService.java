package com.exmple.fiip_backend.itunes.service;

import com.exmple.fiip_backend.itunes.client.ItunesClient;
import com.exmple.fiip_backend.itunes.client.ItunesSearchResponse.ItunesTrack;
import com.exmple.fiip_backend.itunes.dto.ItunesSongDto;
import com.exmple.fiip_backend.playlist.entity.Song;
import com.exmple.fiip_backend.playlist.repository.SongRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import tools.jackson.core.JacksonException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service // 서비스라고 나타냄
public class ItunesService {

    private static final int GENRE_SEARCH_LIMIT = 50; // 검색할 곡의 개수를 50개

    private final ItunesClient itunesClient; // 애플 서버에 음악 검색 요청을 보내는 역할
    private final SongRepo songRepo; // 노래를 저장, 조회

    public ItunesService(ItunesClient itunesClient, SongRepo songRepo) {
        this.itunesClient = itunesClient;
        this.songRepo = songRepo;
    }

    //노래 정보 반환
    public List<ItunesSongDto> searchSongs(String keyword, int limit) {
        return itunesClient.searchSongs(keyword, limit).stream() // 애플ㅇ에 검색
                .map(ItunesSongDto::from) // 노래 하나하나ㄹ를 form클래스에 넣음
                .toList(); // 하나의 리스트로
    }

    @Transactional // DB자겁을 하나로 묶어줌(롤백)
    public List<Song> findOrSaveByGenres(List<String> genres, int limit) { // 노래를 리스트로 반환
        Map<Long, Song> songs = new LinkedHashMap<>(); // 키와 벨류를 한 쌍으로

        // 하나씩 장르 꺼내기
        for (String genre : genres) {
            // 만약 비어있거나, 공백이면
            if (genre == null || genre.isBlank()) {
                continue; // 다음
            }

            List<ItunesTrack> candidates = new ArrayList<>(pickByGenre(searchSafely(genre), genre)); // 음악을 검색, 장르에 맞는 후보곡을 리스트에 담음
            Collections.shuffle(candidates); // 순서를 랜덤

            candidates.stream()
                    .filter(track -> track.trackId() != null) // 후보곡중 하나가 비어있지 않으면
                    .limit(limit) // 최대 개수 제한
                    .map(track -> findOrSave(track, genre)) //각각의 노래를 DB에 저장
                    .forEach(song -> songs.putIfAbsent(song.getId(), song)); // Map에 넣는다

        }

        List<Song> result = new ArrayList<>(songs.values()); // Map를 리스트로 변환
        Collections.shuffle(result); // 순서를 랜덤으로
        return result
                .stream() // 데이터 공백 제거
                .limit(limit) // 최대 곡 제한
                .toList(); // 리스트 모으기
    }



    private List<ItunesTrack> searchSafely(String keyword) {// 노래 목록을 반환
        try {
            return itunesClient.searchSongs(keyword, GENRE_SEARCH_LIMIT); // 노래를 찾아봐라
            // 애플 서버 오류나 나거나, josn오류가 나면
        } catch (RestClientException | JacksonException e) {
            return List.of(); // 빈 리스트 반환
        }
    }

    // 검색된 노래 중 사용지가 선택한 장르에 맞는 노래
    private List<ItunesTrack> pickByGenre(List<ItunesTrack> tracks, String genre) {
        String target = normalize(genre); // 소문자로 바꾸고 특수문자와 공백을 제거
        List<ItunesTrack> matched = tracks.stream()
                .filter(track -> track.primaryGenreName() != null) // 징르 정보가 있는 노래만 선택
                .filter(track -> normalize(track.primaryGenreName()).contains(target)) // 선택한 장르가 포함되어 있는지 확
                .toList(); // 리스트로
        return matched.isEmpty() ? tracks : matched; //일치하는 노래가 없으면 원래 검색 결과, 있으면 해당 노래
    }

    // 가저온 노래가 DB에 이미 있으면 가저오고 없으면 새로 저장
    private Song findOrSave(ItunesTrack track, String genre) {
        return songRepo.findByItunesTrackId(track.trackId()) // 노래 ID를 찾아서 가저옴
                .orElseGet(() -> songRepo.save(new Song( // 없당면
                        track.trackId(),
                        track.trackName(),
                        track.artistName(),
                        track.previewUrl(),
                        track.artworkUrl100(),
                        new ArrayList<>(List.of(genre)) // 리스트로
                )));
    }

    // 장르 이름을 문자열 정리
    private String normalize(String text) {
        return text.toLowerCase().replaceAll("[^a-z0-9가-힣]", ""); // 영문, 소문자, 숫자 한글을 재외한 문자 제거
    }
}
