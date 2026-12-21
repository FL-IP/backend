package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.SavedPlaylist;
import org.springframework.data.jpa.repository.JpaRepository;

// interface : 어떤 메서드를 어떤 형태로 호출 할 수 잇는지 저해 둔 자바 타입

// DB에서 다룰 저장소를 선언
public interface SavedPlaylistRepository extends JpaRepository<SavedPlaylist, Long> {

    // existsBy 기록이 있는지, 회원 id와 플리 id가 둘다 일치하는지
    boolean existsByMemberIdAndPlaylistId(Long memberId, Long playlistId);
}
