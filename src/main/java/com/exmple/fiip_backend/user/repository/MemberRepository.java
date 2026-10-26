package com.exmple.fiip_backend.user.repository;

import com.exmple.fiip_backend.user.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByLoginId(String loginId);

    Optional<Member> findByEmail(String email);

    private final PasswordEncoder passwordEncoder;
}