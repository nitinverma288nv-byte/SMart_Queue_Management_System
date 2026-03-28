package com.Queue.Management.system.Queue.service;

import com.Queue.Management.system.Queue.Entity.UserEntity;
import com.Queue.Management.system.Queue.Repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
    public class AuthService {

        @Autowired
        private UserRepository userRepo;

public UserEntity register(UserEntity userEntity) {

    Optional<UserEntity> existingUser = userRepo
            .findByEmail(userEntity.getEmail());
    if (existingUser.isPresent()){
        throw new RuntimeException("email already exist");
    }

    return userRepo.save(userEntity);
}


    public UserEntity login(String email , String password){
    UserEntity user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));

    if(!user.getPassword().equals(password)){
        throw new RuntimeException("Invalid password");
    }
    return user;
    }
}

