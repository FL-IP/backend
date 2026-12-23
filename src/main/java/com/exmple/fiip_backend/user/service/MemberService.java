package com.exmple.fiip_backend.user.service;

import com.exmple.fiip_backend.playlist.entity.Playlist;
import com.exmple.fiip_backend.playlist.repository.PlaylistRepo;
import com.exmple.fiip_backend.share.entity.GuestShare;
import com.exmple.fiip_backend.share.entity.Share;
import com.exmple.fiip_backend.share.repository.GuestRepo;
import com.exmple.fiip_backend.share.repository.ShareRepo;
import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.domain.SavedPlaylist;
import com.exmple.fiip_backend.user.dto.MemberResponse;
import com.exmple.fiip_backend.user.dto.PlaylistSummary;
import com.exmple.fiip_backend.user.dto.ProfileResponse;
import com.exmple.fiip_backend.user.dto.SignupRequest;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import com.exmple.fiip_backend.user.repository.SavedPlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;

import org.springframework.web.server.ResponseStatusException;

import java.lang.module.ResolutionException;
import java.nio.ReadOnlyBufferException;
import java.util.List;

@Service
@RequiredArgsConstructor // 비즈니스 로직을 처리하는 클래스
public class MemberService {

    private final MemberRepository memberRepository; // 회원조회, 저장
    private final PasswordEncoder passwordEncoder; // 암호화
    private final PlaylistRepo playlistRepo; // 플래이리스트를 DB에서 조회 가능하게
    private final ShareRepo shareRepo;
    private final GuestRepo guestRepo;
    private final SavedPlaylistRepository savedPlaylistRepository;

    // 회원가입 요청을 받아 처리
    public MemberResponse signup(SignupRequest request) {
        validate(request); // 중복 검사

        //중복
        if (memberRepository.findByEmail(request.email()).isPresent()) {
            throw new DuplicateMemberException("이미 사용 중인 이메일입니다.");
        }

        // 회원가입 요청값으로 객체 만듬
        Member member = new Member(
                request.email(),
                request.nickname(),
                request.currentTheme(),
                passwordEncoder.encode(request.pw()),
                request.name()
        );
        return MemberResponse.from(memberRepository.save(member));
        //memberReponse 객체를 반환
    }

    // 로그인한 회원의 이메일로 프로필 띄우는거ㅇ
    public ProfileResponse getMyProfile(String email) {
        // 회원을 찾는다
        Member member = memberRepository.findByEmail(email)
                // 만약 없으면 404
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다"
                ));

        // dto로 줌
        return ProfileResponse.form(member);
    }

    public List<PlaylistSummary> getCreatedPlaylists(String email) {
        Member member = memberRepository.findByEmail(email) // 이메일로 찾은 member

                .orElseThrow(() -> new ResponseStatusException( // 회원이 있다면 member객체에 담고
                        HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다" // 만약 회원이 비어 있으면
                ));

        List<Playlist> playlists =
                playlistRepo.findAllByUserIdOrderByCreatedAtDesc( // userid가 동일한 플리를 모두 찾는다
                        member.getId()); // 회원 아이디를 꺼낸다

        return playlists.stream() // 요소를 처리할 준비
                .map(PlaylistSummary::from) // from에 넣는다
                .toList(); // 리스트로
    }

    public PlaylistSummary archiveSharedPlaylist(String email, String shareToken) {
        if (!StringUtils.hasText(email)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        if (!StringUtils.hasText(shareToken)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "공유 토큰이 필요합니다.");
        }

        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."));

        String token = shareToken.strip();
        Long playlistId = shareRepo.findByShareToken(token)
                .map(Share::getPlaylistId)
                .or(() -> guestRepo.findByGuestToken(token).map(GuestShare::getPlaylistId))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "공유 링크를 찾을 수 없습니다."));
        Playlist playlist = playlistRepo.findById(playlistId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "플레이리스트를 찾을 수 없습니다."));

        Long memberId = member.getId();
        if (!savedPlaylistRepository.existsByMemberIdAndPlaylistId(memberId, playlistId)) {
            try {
                savedPlaylistRepository.saveAndFlush(new SavedPlaylist(null, memberId, playlistId));
            } catch (DataIntegrityViolationException exception) {
                if (!savedPlaylistRepository.existsByMemberIdAndPlaylistId(memberId, playlistId)) {
                    throw exception;
                }
            }
        }

        return PlaylistSummary.from(playlist);
    }

    public List<PlaylistSummary> getSavedPlaylists(String email) {
        if (!StringUtils.hasText(email)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."));

        return savedPlaylistRepository.findSavedPlaylistsByMemberId(member.getId()).stream()
                .map(PlaylistSummary::from)
                .toList();
    }

    // 회원 삭제
    public void deletMember(Long memberId) {
        memberRepository.deleteById(memberId);
    }

    // 회원가입 필수값이 비어있는지
    private void validate(SignupRequest request) {
        if (request == null
                || !StringUtils.hasText(request.email()) // 이메일이 없거나
                || !StringUtils.hasText(request.pw()) // 비번 x
                || !StringUtils.hasText(request.name())) { // 이름 x

            throw new InvalidSignupException("loginId, email, pw, name은 필수입니다.");
        }
    }
}