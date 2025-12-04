package com.devvision.ja.modules.applicant.dto;

import lombok.Getter;
import lombok.Setter;

//Used when server sends data to clients (GET)
@Getter
@Setter
public class EducationDTO {
    private String id;
    private String degree;
    private String institution;
    private Integer fromYear;
    private Integer toYear;
    private Boolean current;
    private Double gpa;

}
