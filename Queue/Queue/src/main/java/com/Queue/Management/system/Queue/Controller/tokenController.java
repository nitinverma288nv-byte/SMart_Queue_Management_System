package com.Queue.Management.system.Queue.Controller;

import com.Queue.Management.system.Queue.Entity.Token;
import com.Queue.Management.system.Queue.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/token")
public class tokenController {

    @Autowired
    private TokenService tokenService;

    @PostMapping("/generate")
    public Token generate (@RequestBody Token token){
        return  tokenService.generateToken(token);
    }

    @GetMapping("/waiting")
    public List<Token> getWaiting(){
        return tokenService.getWaitingTokens();
    }

    @PutMapping("/{id}")
    public Token update( @PathVariable Long id , @RequestParam String Status){
        return tokenService.updateStatus(id, Status);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return tokenService.deleteToken(id);
    }
}
