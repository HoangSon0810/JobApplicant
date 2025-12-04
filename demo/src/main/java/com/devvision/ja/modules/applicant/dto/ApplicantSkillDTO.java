package com.devvision.ja.modules.applicant.dto;

import lombok.Getter;
import lombok.Setter;
import com.devvision.ja.modules.applicant.model.Proficiency;


import java.time.Instant;
import java.util.List;

//Used when server sends data to clients (GET)
@Getter
@Setter
public class ApplicantSkillDTO {
    private String id;
    private String skillName;
    private Proficiency proficiency;
    private Integer yearsOfExperience;
    private List<String> endorsedBy;
    private Instant createdAt;
    private Instant updatedAt;
}
