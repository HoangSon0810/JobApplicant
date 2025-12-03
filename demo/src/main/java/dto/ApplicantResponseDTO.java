package dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ApplicantResponseDTO {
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
