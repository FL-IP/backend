package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


// Member데이터를 관리하고 회원 id가 long타입이라는 뜻
public interface MemberRepository extends JpaRepository<Member, Long> {
    // 이메일로 회원을 찾음(회원가입 할때 조회 결과를 확인해서 중복 검사 활용)
    Optional<Member> findByEmail(String email);
}