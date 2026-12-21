package com.exmple.fiip_backend.user.controller;

import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.dto.PlaylistSummary;
import com.exmple.fiip_backend.user.dto.SignupRequest;
import com.exmple.fiip_backend.user.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.web.bind.annotation.*;

@RestController // json요청과 응답 처리
@RequestMapping("/users") // 기본 주소 설정
@RequiredArgsConstructor // 몰라
public class MemberController {

    //Memberservice를 사용하기 위해
    private final MemberService memberService;

    @PostMapping("/signup") // 주소 설정
    // 두 주소 합하면 /users/signup
    // 회원가입 요청을 받아 처리 -> 201상태로 반환
    public ResponseEntity<MemberResponse> signup(@RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.signup(request));
    }

    @GetMapping("me/playlists/created") // 주소설정
    public List<PlaylistSummary> getCreatedPlaylists (
            @AuthenticationPrincipal String email // 이메일을 넣어준다
    ) {
        return memberService.getCreatedPlaylists(email); // 아까 만든 서비스 메서드에 이메일을 넘김
    }

    @PostMapping("/me/playlists/archive")
    public PlaylistSummary archiveSharedPlaylist(
            @AuthenticationPrincipal String email,
            @RequestBody ArchivePlaylistRequest request
    ) {
        return memberService.archiveSharedPlaylist(email, request.shareToken());
    }

    @GetMapping("/me/playlists/saved")
    public List<PlaylistSummary> getSavedPlaylists(@AuthenticationPrincipal String email) {
        return memberService.getSavedPlaylists(email);
    }

    public record ArchivePlaylistRequest(String shareToken) {
    }
    @DeleteMapping("/me") // user/me를 요청하면
    public ResponseEntity<Void> // 반환 타입
    deleteMember (
            @CurrentSecurityContext(expression = "authentication.details") //필터가 담아둔 회원 번호를 꺼낸다
            Long memberId

    ) {
        memberService.deletMember(memberId); // 번호를 서비스에 넘겨서 dBdptj ghldnjsdmf tkrwp
        return ResponseEntity.noContent() // 비어 있으면
                .build(); // 응답
    }
}