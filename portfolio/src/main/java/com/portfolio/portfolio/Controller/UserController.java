package com.portfolio.portfolio.Controller;

import com.portfolio.portfolio.Dto.LoginDto;
import com.portfolio.portfolio.Dto.RegisterDto;
import com.portfolio.portfolio.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/user")
public class UserController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterDto registerDto){
        authService.registerUser(registerDto);
        return new ResponseEntity<>("User registered", HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto){
        String token =authService.login(loginDto);
        return ResponseEntity.ok(token);
    }
}
