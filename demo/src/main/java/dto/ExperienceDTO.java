package dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExperienceDTO {
    private String id;
    private String jobTitle;
    private String companyName;
    private String fromMonthYear;
    private String toMonthYear;
    private String jobDescription;


}
