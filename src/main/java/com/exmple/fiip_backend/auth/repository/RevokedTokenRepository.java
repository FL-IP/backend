package com.exmple.fiip_backend.auth.reppository;

import com.exmple.fiip_backend.auth.entity.RevokedToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RevokedTokenRepository extends JpaRepository<RevokedToken, String> {
    
}
