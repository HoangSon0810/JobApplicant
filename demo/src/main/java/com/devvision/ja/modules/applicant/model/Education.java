package com.devvision.ja.modules.applicant.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Document (collection = "educations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Education {
    @Id
    private String Id = UUID.randomUUID().toString();

    private String applicantId; //reference to applicant.id

    private String degree; //ex: Bachelor of Engineering
    private String institution; // ex: RMIT Uni

    //Duration: from Year to Year
    private Integer fromYear;
    private Integer toYear;
    private boolean current;

    //optional: GPA 0..4
    private Double GPA;

    private Instant createdAt;
    private Instant updatedAt;


}
