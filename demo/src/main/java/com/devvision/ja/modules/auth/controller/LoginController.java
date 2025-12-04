package com.devvision.ja.modules.auth.controller;

import jakarta.validation.Valid;
import com.devvision.ja.modules.auth.dto.LoginRequest;
import com.devvision.ja.modules.auth.dto.LoginResponse;
import com.devvision.ja.modules.auth.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class LoginController {
    private final LoginService loginService;

    public LoginController(LoginService loginService){
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
        LoginResponse response = loginService.login(request);
        return ResponseEntity.ok(response);
    }
}
