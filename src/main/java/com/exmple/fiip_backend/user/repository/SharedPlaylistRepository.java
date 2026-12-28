package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.SharedPlaylist;
import com.exmple.fiip_backend.user.dto.SharedPlaylistResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// interface : 어떤 메서드가 있어야 하는지 정의하는 설계도

public interface SharedPlaylistRepository extends
        JpaRepository<SharedPlaylist, Long> { // 스프링부트 데이터 JPA에서 제공하는 DB기능
    // 관리할 엔티티, 엔티티 기본키 자료형
    boolean existsByMemberIdAndPlaylistId(Long memberId, Long playlistId); // 공유한 기록에 따라 tf


    // @Query : 직접 작성한 조회 쿼리를 사용하도록 하는 거
    @Query(""" 
        SELECT new com.exmple.fiip_backend.user.dto.SharedPlaylistResponse(
            p.id,
            p.title,
            p.coverUrl,
            s.sharedAt
        )
        FROM SharedPlaylist s
        JOIN Playlist p ON p.id = s.playlistId
        WHERE s.memberId = :memberId
        ORDER BY s.sharedAt DESC
        """)


    // 조회한 결과를 리스트로 반환

    List<SharedPlaylistResponse> findSharedPlaylistsByMemberId(
            // 쿼리의 memberId에 연결
            @Param // 쿼리에 특정 자리에 연결해줌
                    ("memberId") Long memberId
    );
}
