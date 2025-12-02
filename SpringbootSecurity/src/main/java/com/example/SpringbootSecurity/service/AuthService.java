package com.example.SpringbootSecurity.service;

import com.example.SpringbootSecurity.model.User;
import com.example.SpringbootSecurity.repository.UserRepository;
import com.example.SpringbootSecurity.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private UserRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder;
    private JwtService jwtService;

    public AuthService(UserRepository userRepository,BCryptPasswordEncoder passwordEncoder,JwtService jwtService){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }
    public User register(String username,String password){
        if(userRepository.findByUsername(username).isPresent()){
            throw new RuntimeException("User already existed");
        }
        User u=new User();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole("ROLE_USER");
        return userRepository.save(u);
    }
    public String login(String username,String rawpassword){
        User user=userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found"));
        if(!passwordEncoder.matches(rawpassword,user.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }
        return jwtService.generateToken(user.getUsername(),user.getRole());
    }

}
