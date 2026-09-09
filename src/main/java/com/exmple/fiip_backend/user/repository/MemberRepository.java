package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.Member;

import java.util.Optional;

public interface MemberRepository {

    Member save(Member member);

    Optional<Member> findById(Long id);

    Optional<Member> findByemail(Long eamil);

    Optional<Member> findByName(String name);

}
