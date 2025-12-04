package com.devvision.ja.modules.applicant.model;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Document(collection = "resumes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume {
    private String resumeId = UUID.randomUUID().toString();
    private String applicantId;
    private String headline;
    private String objective;

    @Builder.Default
    @Field("education")
    private List<Education> educationList = new ArrayList<>();

    @Builder.Default
    @Field("experience")
    private List<Experience> experienceList = new ArrayList<>();

    @Builder.Default
    private List<String> skills = new ArrayList<>();

    @Builder.Default
    private List<String> certifications = new ArrayList<>();

    private Instant createdAt;
    private Instant updatedAt;
}
