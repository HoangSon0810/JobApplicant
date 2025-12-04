package com.devvision.ja.modules.applicant.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

//Used when clients send data to server (POST/PUT)
@Getter
@Setter
public class ApplicantRequest {
    @Email
    private String email;

    @Size(min = 8, message = "password must be at least 8 characters")
    private String password; //optional: only set when changing password

    @Size(max = 32)
    private String phone;

    private String address;
    private String city;
    private String country;

    @Size(max = 1000)
    private String objectiveSummary;


}
