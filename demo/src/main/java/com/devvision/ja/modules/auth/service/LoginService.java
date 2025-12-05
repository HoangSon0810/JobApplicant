package com.devvision.ja.modules.auth.service;

import com.devvision.ja.common.utils.JwtTokenUtil;
import com.devvision.ja.modules.applicant.model.Applicant;
import com.devvision.ja.modules.applicant.repository.ApplicantRepository;
import com.devvision.ja.modules.auth.dto.LoginRequest;
import com.devvision.ja.modules.auth.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final ApplicantRepository applicantRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;

    @Autowired
    public LoginService(ApplicantRepository applicantRepository,
                        AuthenticationManager authenticationManager,
                        JwtTokenUtil jwtTokenUtil){
        this.applicantRepository = applicantRepository;
        this.authenticationManager = authenticationManager;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    public LoginResponse login (LoginRequest request){
        //Find applicant by email
        Applicant applicant = applicantRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        //Check activation
        if(!Boolean.TRUE.equals(applicant.getIsActivated())){
            throw new IllegalArgumentException("Account is not activated. Please check your email");
        }

        //Authenticate email and password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        //Generate token with applicantId and role
        String token = jwtTokenUtil.generateToken(applicant.getId(), applicant.getRole());
        return LoginResponse.builder()
                .token(token)
                .applicantId(applicant.getId())
                .role(applicant.getRole())
                .expiresIn(3600)
                .build();
    }
}
