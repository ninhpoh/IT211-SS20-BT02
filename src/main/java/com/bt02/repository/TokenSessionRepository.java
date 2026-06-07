package com.bt02.repository;

import com.bt02.model.entity.Account;
import com.bt02.model.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {
    List<TokenSession> findByAccount(Account account);
    Optional<TokenSession> findByRefreshTokenValue(String token);
}