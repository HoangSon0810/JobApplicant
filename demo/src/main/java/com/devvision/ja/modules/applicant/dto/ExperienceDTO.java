package com.devvision.ja.modules.applicant.dto;

import lombok.Getter;
import lombok.Setter;

//Used when server sends data to clients (GET)
@Getter
@Setter
public class ExperienceDTO {
    private String id;
    private String jobTitle;
    private String companyName;
    private String fromMonthYear;
    private String toMonthYear;
    private String jobDescription;

}
