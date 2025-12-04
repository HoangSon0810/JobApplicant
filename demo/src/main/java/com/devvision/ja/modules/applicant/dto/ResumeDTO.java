package com.devvision.ja.modules.applicant.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

//Used when server sends data to clients (GET)
@Getter
@Setter
public class ResumeDTO {
    private String resumeId;
    private String headline;
    private String objective;
    private List<EducationDTO> education = new ArrayList<>();
    private List<ExperienceDTO> experience = new ArrayList<>();
    private List<String> skills = new ArrayList<>();
    private List<String> certifications = new ArrayList<>();


}
