package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    Member svae(Member member);
    Optional<Member> findById(Long id); // id 찾아옴
    Optional<Member> findbyName(String name); // name 찾아옴
    List<Member> findAll(); // 모든 회원 리스트를 저장
}
