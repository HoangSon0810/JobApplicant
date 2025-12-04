package com.devvision.ja.modules.auth.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {
    private String token;
    private String applicantId;
    private long expiresIn; //seconds
}
