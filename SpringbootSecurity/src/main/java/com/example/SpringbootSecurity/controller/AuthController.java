package com.example.SpringbootSecurity.controller;

import com.example.SpringbootSecurity.service.AuthService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest r){
        authService.register(r.getUsername(),r.getPassword());
        return  ResponseEntity.ok("Registerd");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest r){
        String token=authService.login(r.getUsername(),r.getPassword());
        return  ResponseEntity.ok(new JwtResponse(token));
    }



    @Data
    static class  RegisterRequest{
        private String username;
        private String password;
    }

    @Data
    static class  LoginRequest{
        private String username;
        private String password;
    }

    @Data
    @AllArgsConstructor
    static class  JwtResponse{
        private String token;
    }


}
