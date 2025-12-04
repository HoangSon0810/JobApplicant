package com.devvision.ja.modules.applicant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

//Used when clients send data to server (POST/PUT)
@Getter
@Setter
public class ExperienceRequest {
    @NotBlank
    private String jobTitle;

    // mm-yyyy format; validators check it; toMonthYear can be null if current == true
    @Pattern(regexp = "^(0[1-9]|1[0-2])-[0-9]{4}$", message = "fromMonthYear must be in MM-yyyy format")
    private String fromMonthYear;

    @Pattern(regexp = "^(0[1-9]|1[0-2])-[0-9]{4}$", message = "toMonthYear must be in MM-yyyy format")
    private String toMonthYear;

    @Size(max = 2000)
    private String jobDescription;

    private String companyName;

}
