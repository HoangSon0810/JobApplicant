package com.devvision.ja.modules.applicant.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Document(collection = "applicants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Applicant {
    @Id
    private String id = UUID.randomUUID().toString();

    private String fullName;

    @Indexed(unique = true)
    private String email;

    private String password; //store hash password (bcrypt)

    private String phone;
    private String stressAddress;
    private String city;
    private String country;
    private Role role;

    private String profileImageUrl;
    private Boolean isActivated = false;
    private Boolean isArchived = false;
    private String objectiveSummary;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    private Instant deletedAt;

    private List<Education> educations = new ArrayList<>();
    private List<Experience> experiences = new ArrayList<>();

}
