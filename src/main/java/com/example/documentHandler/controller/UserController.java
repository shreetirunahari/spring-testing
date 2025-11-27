package com.example.documentHandler.controller;

import com.example.documentHandler.exceptionHandler.ApiResponse;
import com.example.documentHandler.model.Users;
import com.example.documentHandler.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService service;
    @GetMapping
    public String greet(){
        return "welcome to doc's project";
    }

    @PostMapping("/login-doc")
    public String login(@RequestBody Users user){
      return service.verifyUser(user);
    }
    @PostMapping("/register-doc")
    public ResponseEntity<ApiResponse<?>> register(@Valid @RequestBody Users user){
        String res= service.registerUser(user);
        ApiResponse<?> response= ApiResponse.<String>builder()
                .success(true)
                .message("User registered successfully")
                .data(res)
                .build();
         return ResponseEntity.ok(response);
    }
    @GetMapping("/users")
    public List<Users> getUsers(){
        return service.getUsers();
    }
}
