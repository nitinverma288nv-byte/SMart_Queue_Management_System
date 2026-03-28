package com.Queue.Management.system.Queue.Controller;

import com.Queue.Management.system.Queue.Entity.UserEntity;
import com.Queue.Management.system.Queue.dto.ResponseDto;
import com.Queue.Management.system.Queue.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
//    public UserEntity Register(@RequestBody UserEntity userEntity){
//        return  authService.register(userEntity);
    public ResponseEntity<?> register(@RequestBody UserEntity userEntity){
        try{
            UserEntity user = authService.register(userEntity);
            return ResponseEntity.ok(new ResponseDto(200,"User registered successfully",user));
        }catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseDto(500,e.getMessage(),null));
        }
    }
    @PostMapping("/login")
//     public UserEntity login(@RequestParam String email , @RequestParam String password){
//        return authService.login(email,password);
    public ResponseEntity<?>login(@RequestBody UserEntity user){
        try{
            UserEntity loggedInUser = authService.login(user.getEmail(), user.getPassword());
            return ResponseEntity.ok(new ResponseDto(200,"Login successful",user));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ResponseDto(500,"internal server Error",null));
        }
    }
}
