package com.devvision.ja.modules.applicant.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.devvision.ja.modules.applicant.model.Education;
import com.devvision.ja.modules.applicant.model.Experience;


import java.util.List;

//Used when clients send data to server (POST/PUT)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResumeRequest {
    @Size(max = 200)
    private String headline;

    @Size(max = 500)
    private String objective;
    private List<Education> educations;
    private List<Experience> experiences;
    private List<String> skills;
    private List<String> certifications;
}
