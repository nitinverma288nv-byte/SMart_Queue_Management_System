package com.Queue.Management.system.Queue.service;

import com.Queue.Management.system.Queue.Entity.Token;
import com.Queue.Management.system.Queue.Repository.TokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TokenService {

        @Autowired
        private TokenRepository tokenRepo;

        public Token generateToken(Token token) {
            token.setStatus("WAITING");
            return tokenRepo.save(token);
        }

        public List<Token> getWaitingTokens() {
            return tokenRepo.findByStatus("WAITING");
        }

        public Token updateStatus(Long id, String status) {
            Optional<Token> optional = tokenRepo.findById(id);
            if (optional.isPresent()) {
                Token t = optional.get();
                t.setStatus(status);
                return tokenRepo.save(t);
            }
            throw  new RuntimeException("Token not found...");
        }
    public String deleteToken(Long id) {
        tokenRepo.deleteById(id);
        return "Token Deleted Successfully";
    }
    }

