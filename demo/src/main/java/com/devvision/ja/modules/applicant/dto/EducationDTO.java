package com.devvision.ja.modules.applicant.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

//Used when server sends data to clients (GET)
@Getter
@Setter
public class EducationDTO {
    private String id = UUID.randomUUID().toString();
    private String applicantId;
    private String degree;
    private String institution;
    private Integer fromYear;
    private Integer toYear;
    private Double gpa;
    private Instant createdDate;
    private Instant updatedDate;

}
