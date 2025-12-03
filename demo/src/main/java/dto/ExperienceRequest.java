package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ExperienceRequest {
    @NotBlank
    private String jobTitle;

    // mm-yyyy format; validators check it; toMonthYear can be null if current == true
    @Pattern(regexp = "^(0[1-9]|1[0-2])-[0-9]{4}$", message = "fromMonthYear must be in MM-yyyy format")
    private String fromMonthYear;

    @Pattern(regexp = "^(0[1-9]|1[0-2])-[0-9]{4}$", message = "toMonthYear must be in MM-yyyy format")
    private String toMonthYear;

    @Size(max = 2000)
    private String jobDescription;

    private String companyName;

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getFromMonthYear() {
        return fromMonthYear;
    }

    public void setFromMonthYear(String fromMonthYear) {
        this.fromMonthYear = fromMonthYear;
    }

    public String getToMonthYear() {
        return toMonthYear;
    }

    public void setToMonthYear(String toMonthYear) {
        this.toMonthYear = toMonthYear;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
