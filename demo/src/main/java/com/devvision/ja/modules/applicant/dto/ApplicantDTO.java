package com.devvision.ja.modules.applicant.dto;

import lombok.*;

import java.util.List;

//Used when server sends data to clients (GET)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ApplicantDTO {
    private String id;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String country;
    private String objectiveSummary;

    private List<EducationDTO> educations;
    private List<ExperienceDTO> experiences;

}
