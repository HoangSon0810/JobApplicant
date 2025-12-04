package com.devvision.ja.modules.applicant.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import com.devvision.ja.modules.applicant.model.Proficiency;


//Used when clients send data to server (POST/PUT)
@Getter
@Setter
public class ApplicantSkillRequest {
    @NotBlank (message = "Skill name is required")
    @Size(min = 2, max = 50, message = "Skill name must be between 2 and 50 characters")
    @Pattern(regexp = "^[a-zA-Z0-9#\\\\+\\\\-\\\\s\\\\.\\\\(\\\\)]+$",
            message = "Skill name contains invalid characters")
    private String skillName;

    private Proficiency proficiency;

    @Min(value = 0, message = "Years of experience cant be negative number")
    @Max(value = 50, message = "Years of experience seems unrealistic")
    private Integer yearsOfExperience;
}
