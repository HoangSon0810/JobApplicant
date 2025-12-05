package com.devvision.ja.modules.auth.dto;

import com.devvision.ja.modules.applicant.model.Role;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {
    private String token;
    private String applicantId;
    private Role role;
    private long expiresIn; //seconds
}
