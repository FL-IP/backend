package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// 레포지토리 : DB데이터를 조회, 저장 삭제

// Member데이터를 관리하고 회원 id가 long타입이라는 뜻
public interface MemberRepository extends JpaRepository<Member, Long> {
    // 이메일로 회원을 찾음(회원가입 할때 조회 결과를 확인해서 중복 검사 활용)
    Optional<Member> // member객체가 들어 있을수도 있다?
    findByEmail(String email); // 이메일을 가저음
    boolean existsByIdAndEmail(Long id, String email); // ID와 이메일이 둘 다 일치하는 회원이 있는지 확인한다

    @Modifying // 데이터를 변경하는 퀴리
    // 쿼리
    @Query(""" 
    UPDATE Member m SET m.totalListeningSeconds = 
    m.totalListeningSeconds + :seconds
    WHERE m.id = :memberId""")
    int addListeningTime(
            @Param("memberId") Long memberId, // 수정된 Db행의 개수를 반환
            @Param("seconds") Long seconds // 청취시간을 추가하는 메서드 이름
    );
}