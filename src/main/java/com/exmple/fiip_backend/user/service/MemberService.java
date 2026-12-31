package com.exmple.fiip_backend.user.service;

import com.exmple.fiip_backend.playlist.entity.Playlist;
import com.exmple.fiip_backend.playlist.repository.PlaylistRepo;
import com.exmple.fiip_backend.share.entity.GuestShare;
import com.exmple.fiip_backend.share.entity.Share;
import com.exmple.fiip_backend.share.repository.GuestRepo;
import com.exmple.fiip_backend.share.repository.ShareRepo;
import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.domain.SavedPlaylist;
import com.exmple.fiip_backend.user.dto.*;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import com.exmple.fiip_backend.user.repository.SavedPlaylistRepository;
import com.exmple.fiip_backend.user.repository.SharedPlaylistRepository;
import jakarta.transaction.Transactional;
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
    private final SharedPlaylistRepository sharedPlaylistRepository;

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


    @Transactional // DB작업을 하나의 작업 단위로 묶어서 처리
    public ProfileResponse updateMMyProfile(String email, ProfileUpdateRequest request) {

        // 회원 찾고 없으면 404
        Member member =
                memberRepository.findByEmail(email)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다"
                        ));


        //만약 닉네임이 없는게 아니라면
        if (request.nickname() != null) {
            // 닉네임을 공식없이 넣는다
            String nickname =
                    request.nickname().strip();

            // 만약 닉네임이 비어 있거나,  50자보다 닉네임이 길면
            if (nickname.isBlank() || nickname.length() > 50){
                // 400
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "닉네임은 50자 보다 적게 입력해주세요"
                );
            }

            // 닉네임 설정
            member.setNickname(nickname);
        }

        // 사용자가 이미지 초기화를 요청했다면
        if (request.resetProfileImage()) {
            member.setProfileImageUrl(null); // 비우기
            //만약 이미지가 있으면
        } else if (request.profileImageUrl() != null) {
            // 공백제거해서 넣고
            String imageUrl = request.profileImageUrl().strip();


            // 만약이미지가 공백이거나 500자를 넘으면
            if (imageUrl.isBlank() || imageUrl.length() > 500) {
                // 400
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "잘못된 이미지 주소입니다"
                );
            }
            // 세팅
            member.setProfileImageUrl(imageUrl);
        }
        // dto로 반환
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

    public List<SharedPlaylistResponse> getSharedPlaylists(Long memberId) {
        return sharedPlaylistRepository.findSharedPlaylistsByMemberId(memberId);
    }

    @Transactional // DB작업을 하나의 작업 단위로 묶는다
    public void addListeningTime(Long memberId, ListeningTimeRequest request) {
        Long seconds = request.seconds(); //청취시간을 꺼네 저장

        // 만약 청취시간이 없거나, 0이면
        if (seconds == null || seconds <= 0) {
            // 오류 발생
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "잘못된 청취시간 입니다" // 400
            );
        }

        int result = memberRepository.addListeningTime(memberId, seconds); // 청취시간 추가
        // 수정되면 1 수정이 안되면 0

        // 만약 0이면
        if (result == 0) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다" // 404
            );
        }
    }


    // 총 청취시간 조회 메서드
    public ListeningStatsResponse getListeningStats(Long memberId) {



        // 회원을 찾는다
        Member member = memberRepository.findById(memberId)
                .orElseThrow( // 만약 없으면
                        () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다" //404
        ));

        return new ListeningStatsResponse(member.getTotalListeningSeconds()); // 청취시간을 준당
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