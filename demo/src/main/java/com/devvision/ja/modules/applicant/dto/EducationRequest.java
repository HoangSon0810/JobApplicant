package com.devvision.ja.modules.applicant.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Used when clients send data to server (POST/PUT)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EducationRequest {
    @NotBlank
    private String degree;

    @NotBlank
    private String institution;

    @NotNull
    private Integer fromYear;

    //toYear may be null if current == true
    private Integer toYear;
    private Boolean current = false;

    @Min(0)
    @Max(4)
    private Double GPA;

}
