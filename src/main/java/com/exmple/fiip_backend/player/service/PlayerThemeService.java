package com.exmple.fiip_backend.player.service;


import com.exmple.fiip_backend.user.domain.Member;
import com.exmple.fiip_backend.user.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service // 이 클래스를 스프링에 등록
@RequiredArgsConstructor // memberRepository를 받는 생성자를 만듬
public class PlayerThemeService {


    private final MemberRepository memberRepository;

    public String changeTheme(String email, String currentTheme) {
        // LP가 아니고, CASSETTE가 아니고, CD가 아니면 -> 참
        if (!"LP".equals(currentTheme) && !"CASSETTE".equals(currentTheme) && !"CD".equals(currentTheme)) {
            // 조건이 참이면
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "LP, CASSETTE, CD중 하나를 선택하세요"
            );
        }

        // 이메일을 찾음
        Member member = memberRepository.findByEmail(email) // 이메일로 DB조회
                .orElseThrow(() -> new ResponseStatusException( // 만약 비어있으면
                        HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다" // 이거
                ));

        member.changeTheme(currentTheme); // member의 테마값을 바꾼다

        Member savedMember = memberRepository.save(member); // DB에 저장
        return savedMember.getCurrentTheme(); //호출한 곳에 테마를 돌려준다
    }

    public String getCurrentTheme(String email) { // 이메일로 회원을 찾고 테마를 저장
        Member member = memberRepository.findByEmail(email) // 이메일로 회원을 찾음
                .orElseThrow(() -> new ResponseStatusException( // 비어있으면
                        HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다" // 출력
                ));

        return member.getCurrentTheme(); // 테마를 돌려줌
    }

}
