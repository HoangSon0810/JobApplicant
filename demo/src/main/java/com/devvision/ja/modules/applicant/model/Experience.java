package com.devvision.ja.modules.applicant.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Document (collection = "experiences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Experience {
    @Id
    private String id = UUID.randomUUID().toString();

    private String applicantId; //reference to applicant id

    private String jobTitle;

    private String companyName;

    //store month-year string in format MM-yyyy
    private String fromMonthYear;
    private String toMonthYear;
    private String jobDescription;

    private Instant createdAt;
    private Instant updatedAt;


}
