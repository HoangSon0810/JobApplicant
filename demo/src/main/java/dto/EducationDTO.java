package dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EducationDTO {
    private String id;
    private String degree;
    private String institution;
    private Integer fromYear;
    private Integer toYear;
    private Boolean current;
    private Double gpa;

}
