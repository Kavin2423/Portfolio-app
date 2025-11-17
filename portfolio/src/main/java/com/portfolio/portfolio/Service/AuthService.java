package com.portfolio.portfolio.Service;

import com.portfolio.portfolio.Config.JwtTokenProvider;
import com.portfolio.portfolio.Dto.LoginDto;
import com.portfolio.portfolio.Dto.RegisterDto;
import com.portfolio.portfolio.Entity.PersonalDetails;
import com.portfolio.portfolio.Entity.User;
import com.portfolio.portfolio.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Transactional
    public User registerUser(RegisterDto registerDto) {
        Optional<User> existingUser =userRepository.findByEmail(registerDto.getEmail());
        if(existingUser.isPresent()){
            throw new IllegalStateException("Email already in use. Please register with new Email");
        }
        User newUser = new User();
        newUser.setEmail(registerDto.getEmail());
        newUser.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        PersonalDetails personalDetails = new PersonalDetails();
        personalDetails.setName(registerDto.getName());
        personalDetails.setEmail(registerDto.getEmail());
        //bidirectional relationship establishment
        newUser.setPersonalDetails(personalDetails);
        personalDetails.setUser(newUser);
        return userRepository.save(newUser);
    }

    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
           loginDto.getEmail(),
           loginDto.getPassword()
        ));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtTokenProvider.generateToken(authentication);
    }
}
