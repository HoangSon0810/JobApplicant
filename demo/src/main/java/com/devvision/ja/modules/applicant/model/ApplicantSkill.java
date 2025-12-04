package com.devvision.ja.modules.applicant.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "applicant_skills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ApplicantSkill {
    @Id
    private String id;

    private String applicantId; //FK to Applicant
    private String skillId;
    private String skillName; //ex: Java, React, Typescript,...

    private Proficiency proficiency;
    private Integer yearsOfExperience;

    @Builder.Default
    private List<String> endorsedBy = new ArrayList<>();

    private Instant createdAt;
    private Instant updatedAt;
}
