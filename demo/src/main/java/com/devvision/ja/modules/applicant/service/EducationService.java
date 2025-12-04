//DONE
package com.devvision.ja.modules.applicant.service;

import com.devvision.ja.modules.applicant.dto.EducationDTO;
import com.devvision.ja.modules.applicant.dto.EducationRequest;
import com.devvision.ja.modules.applicant.model.Education;
import com.devvision.ja.modules.applicant.repository.EducationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import java.time.Instant;
import java.util.List;

@Service
public class EducationService {

    private final EducationRepository educationRepository;

    @Autowired
    public EducationService(EducationRepository educationRepository){
        this.educationRepository = educationRepository;
    }

    //ADD
    public Education addEducation (EducationRequest request){
        //Validate years
        if(request.getCurrent() == null) request.setCurrent(false);
        if(!request.getCurrent() && request.getToYear() != null && request.getToYear() < request.getFromYear()) {
            throw new IllegalArgumentException("toYear must be equal or greater than fromYear");
        }
        if(request.getGPA() != null && (request.getGPA() < 0 || request.getGPA() > 4)){
            throw new IllegalArgumentException("GPA must be between 0 and 4");
        }

        Education e = new Education();

        e.setDegree(request.getDegree());
        e.setInstitution(request.getInstitution());
        e.setFromYear(request.getFromYear());
        e.setToYear(request.getToYear());
        e.setCurrent(request.getCurrent());
        e.setGPA(request.getGPA());
        e.setCreatedAt(Instant.now());
        e.setUpdatedAt(Instant.now());

        return educationRepository.save(e);
    }

    //UPDATE
    public Education updateEducation(String applicantId, String educationId, EducationRequest request){
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new IllegalArgumentException("Cant find education with id: " + educationId));

        //Security check
        if(!education.getApplicantId().equals(applicantId)){
            throw new SecurityException("Not allowed to edit another user's education");
        }

        //Validate years logic
        boolean isCurrent = request.getCurrent() != null && request.getCurrent();
        if(!isCurrent && request.getToYear() != null && request.getToYear() < request.getFromYear()){
            throw new IllegalArgumentException("toYear must be equal or greater than fromYear");
        }

        //Validate GPA
        if(request.getGPA() != null && (request.getGPA() < 0 || request.getGPA() > 4)){
            throw new IllegalArgumentException("GPA must be between 0 and 4");
        }

        //Update fields
        education.setDegree(request.getDegree());
        education.setInstitution(request.getInstitution());
        education.setFromYear(request.getFromYear());
        education.setToYear(isCurrent ? null : request.getToYear());
        education.setCurrent(isCurrent);
        education.setGPA(request.getGPA());
        education.setUpdatedAt(Instant.now());

        return educationRepository.save(education);
    }

    //DELETE
    public void deleteEducationByApplicant(String applicantId, String educationId){
        Education e = educationRepository.findById(educationId)
                .orElseThrow(() -> new IllegalArgumentException("Education not found"));

        if(!e.getApplicantId().equals(applicantId)) {
            throw new SecurityException("Not allowed to delete another user's education");
        }
        educationRepository.deleteById(educationId);
    }

    //GET all for applicant
    public List<EducationDTO> getEducationsByApplicantId (String applicantId){
        return educationRepository.findByApplicantIdOrderByFromYearDesc(applicantId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    //GET one by ID
    public EducationDTO getEducationById(String applicantId, String educationId){
        Education education = educationRepository.findById(educationId)
                .orElseThrow(()-> new IllegalArgumentException("Education not found"));
        if(!education.getApplicantId().equals(applicantId)){
            throw new SecurityException("Not authorized");
        }
        return toDTO(education);
    }

    public EducationDTO toDTO(Education education){
        EducationDTO educationDTO = new EducationDTO();
        educationDTO.setId(education.getId());
        educationDTO.setDegree(education.getDegree());
        educationDTO.setInstitution(education.getInstitution());
        educationDTO.setFromYear(education.getFromYear());
        educationDTO.setToYear(education.getToYear());
        educationDTO.setCurrent(education.isCurrent());
        educationDTO.setGpa(education.getGPA());
        return educationDTO;
    }
}
