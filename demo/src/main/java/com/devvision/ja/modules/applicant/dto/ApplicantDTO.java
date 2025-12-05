package com.devvision.ja.modules.applicant.dto;

import com.devvision.ja.modules.applicant.model.Role;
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
    private String fullName;
    private String email;
    private String password;
    private String phone;
    private String streetAddress;
    private String city;
    private String country;
    private Role role;
    private String profileImageUrl;
    private String objectiveSummary;

    private List<EducationDTO> educations;
    private List<ExperienceDTO> experiences;

}
