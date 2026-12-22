package com.exmple.fiip_backend.itunes.dto;

import com.exmple.fiip_backend.itunes.client.ItunesSearchResponse;

// 프론트엔드에 전달할 노래 정보를 담는 DTO
public record ItunesSongDto(
        Long trackId, // 노래 고유 번호
        String title, // 노래 재목
        String artist, // 가수 이름
        String album, // 엘범 이름
        String previewUrl, // 미리듣기 주소
        String artworkUrl, // 엘범 이미지
        String genre, // 장르
        Long durationMillis // 길이
) {

    public static ItunesSongDto from(ItunesSearchResponse.ItunesTrack track) {
        return new ItunesSongDto(
                track.trackId(),
                track.trackName(),
                track.artistName(),
                track.collectionName(),
                track.previewUrl(),
                track.artworkUrl100(),
                track.primaryGenreName(),
                track.trackTimeMillis()
        );
    }
}
