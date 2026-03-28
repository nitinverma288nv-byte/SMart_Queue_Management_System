package com.Queue.Management.system.Queue.Repository;

import com.Queue.Management.system.Queue.Entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TokenRepository extends JpaRepository<Token, Long> {
    List<Token> findByStatus(String status);
}