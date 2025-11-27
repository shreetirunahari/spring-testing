package com.example.documentHandler.service;

import com.example.documentHandler.model.Users;
import com.example.documentHandler.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepo repo;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    private BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(10);
    public String registerUser(Users user){
        user.setPassword(encoder.encode(user.getPassword()));
        Users u1=null;
        u1=repo.findByUsername(user.getUsername());
        System.out.println("user : "+u1);
        if(u1 ==null){
        repo.save(user);
        return "user registered successfully";
        }else{
            return "failed user ";
        }
    }

    public String verifyUser(Users user) {
        System.out.println("user data : "+user);
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated()){

            return jwtService.generateToken(user.getUsername());
        }
        return "failed";

    }

    public List<Users> getUsers() {
        return repo.findAll();
    }
}
