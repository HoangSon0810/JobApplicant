package com.devvision.ja.modules.applicant.service;


import com.devvision.ja.modules.applicant.dto.ApplicantDTO;
import com.devvision.ja.modules.applicant.dto.EducationDTO;
import com.devvision.ja.modules.applicant.dto.ExperienceDTO;
import com.devvision.ja.modules.applicant.model.Applicant;
import com.devvision.ja.modules.applicant.model.Education;
import com.devvision.ja.modules.applicant.model.Experience;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.stream.Collectors;

@Component
public class ApplicantProfile {

    public ApplicantDTO assemble(Applicant applicant, List<Education> educations, List<Experience> experiences){
        ApplicantDTO dto = new ApplicantDTO();
        dto.setId(applicant.getId());
        dto.setEmail(applicant.getEmail());
        dto.setPhone(applicant.getPhone());
        dto.setStreetAddress(applicant.getStressAddress());
        dto.setCity(applicant.getCity());
        dto.setCountry(applicant.getCountry());
        dto.setObjectiveSummary(applicant.getObjectiveSummary());

        List<EducationDTO> educationDTO = educations.stream().map(e ->{
            EducationDTO ed = new EducationDTO();
            ed.setId(e.getId());
            ed.setDegree(e.getDegree());
            ed.setInstitution(e.getInstitution());
            ed.setFromYear(e.getFromYear());
            ed.setToYear(e.getToYear());
            ed.setGpa(e.getGPA());
            return ed;
        }).collect(Collectors.toList());

        List<ExperienceDTO> experienceDTO = experiences.stream().map(e ->{
            ExperienceDTO ex = new ExperienceDTO();
            ex.setId(e.getId());
            ex.setJobTitle(e.getJobTitle());
            ex.setCompanyName(e.getCompanyName());
            ex.setFromMonthYear(e.getFromMonthYear());
            ex.setToMonthYear(e.getToMonthYear());
            ex.setJobDescription(e.getJobDescription());
            return ex;
        }).collect(Collectors.toList());

        dto.setEducations(educationDTO);
        dto.setExperiences(experienceDTO);
        return dto;
    }
}
