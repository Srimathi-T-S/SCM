package com.SupplyChainManagement.SupplyChainManagement.token.repo;


import com.SupplyChainManagement.SupplyChainManagement.token.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    UUID deleteByUserId(UUID userId);
}
