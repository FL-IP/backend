package com.exmple.fiip_backend.user.controller;

import com.exmple.fiip_backend.user.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.exmple.fiip_backend.user.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.web.bind.annotation.*;


@Tag(name = "회원", description = "회원가입, 내 플레이리스트, 회원 탈퇴 API")
@RestController // json요청과 응답 처리
@RequestMapping("/users") // 기본 주소 설정
@RequiredArgsConstructor // 몰라
public class MemberController {

    //Memberservice를 사용하기 위해
    private final MemberService memberService;

    @Operation(summary = "회원가입", description = "새 회원을 등록합니다. 성공 시 201을 반환합니다.")
    @PostMapping("/signup") // 주소 설정
    // 두 주소 합하면 /users/signup
    // 회원가입 요청을 받아 처리 -> 201상태로 반환
    public ResponseEntity<MemberResponse> signup(@RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.signup(request));
    }

    @Operation(summary = "내 프로필 조회",  description = "로그인한 회원의 프로필을 조회합니다")
    //users/me 가 된다.
    // 프론트한테 보냄
    @GetMapping("/me")
    public ProfileResponse getMyProfile(
            // 이메일을 가저온다
            @AuthenticationPrincipal String email
    ) {
        // 회원의 프로필 정보를 반환
        return memberService.getMyProfile(email);
    }

    @Operation(summary = "내 프로필 수정", description = "닉네임과 프로필 이미지를 수정합니다")
    @PatchMapping("/me")
    public ProfileResponse updateMyProfile(
            @AuthenticationPrincipal String eamil,
            @RequestBody ProfileUpdateRequest request
    ) {
        return memberService.updateMMyProfile(eamil, request);
    }

    @Operation(summary = "내가 만든 플레이리스트 조회", description = "로그인한 회원이 만든 플레이리스트 목록을 조회합니다.")
    @GetMapping("me/playlists/created") // 주소설정
    public List<PlaylistSummary> getCreatedPlaylists (
            @AuthenticationPrincipal String email // 이메일을 넣어준다
    ) {
        return memberService.getCreatedPlaylists(email); // 아까 만든 서비스 메서드에 이메일을 넘김
    }

    @Operation(summary = "공유받은 플레이리스트 보관", description = "공유 토큰(shareToken)으로 받은 플레이리스트를 내 보관함에 저장합니다.")
    @PostMapping("/me/playlists/archive")
    public PlaylistSummary archiveSharedPlaylist(
            @AuthenticationPrincipal String email,
            @RequestBody ArchivePlaylistRequest request
    ) {
        return memberService.archiveSharedPlaylist(email, request.shareToken());
    }

    @Operation(summary = "보관한 플레이리스트 조회", description = "로그인한 회원이 보관한 플레이리스트 목록을 조회합니다.")
    @GetMapping("/me/playlists/saved")
    public List<PlaylistSummary> getSavedPlaylists(@AuthenticationPrincipal String email) {
        return memberService.getSavedPlaylists(email);
    }

    @Operation(summary = "내가 공유한 플레이리스트 조회", description = "로그인한 회원의 플레이리스트를 최초 공유 시각 기준 최신순으로 조회합니다.")
    @GetMapping("/me/playlists/shared")
    public List<SharedPlaylistResponse> getSharedPlaylists(
            @CurrentSecurityContext(expression = "authentication.details") Long memberId
    ) {
        return memberService.getSharedPlaylists(memberId);
    }

    @Operation(summary = "청취시간 추가", description = "회원의 청취시간을 누적합니다") // 스웨겅
    @PostMapping("me/listeningtime") // 주소설정
    public
    ResponseEntity<Void> // HTTP의 응답을 담는다, 응답을 줄건 없다
    addListeningTime(
            @CurrentSecurityContext(expression = "authentication.details") Long memberId, // 로그인한 회원의 인증 정보에서 회원 정보를 꺼넴
            @RequestBody ListeningTimeRequest request // 응답 데이터를 받는다
    ) {
        memberService.addListeningTime(memberId, request); // 회원을 찾아서 시간을 저장
        return ResponseEntity // HTTP
                .noContent() // 204
                .build(); // 설정한 내용으로 응답 객체를 완성
    }

    @Operation(summary = "총 청취시간 조회", description = "회원의 총 청취시간을 조회합니다") // 스웨거
    @GetMapping("me/listening-stats") // api설정
    public ListeningStatsResponse getListeningStats(
            @CurrentSecurityContext(expression = "authentication.details") Long memberId // 회원 정보를 가저옴
    ) {
        return memberService.getListeningStats(memberId); // 회원의 청취시간 조회ㅣ
    }


    public record ArchivePlaylistRequest(String shareToken) {
    }
    @Operation(summary = "회원 탈퇴", description = "로그인한 회원을 탈퇴 처리합니다. 성공 시 204를 반환합니다.")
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