package service;

import dto.EducationRequest;
import model.Education;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.EducationRepository;


import java.time.Instant;
import java.util.List;

@Service
public class EducationService {

    private final EducationRepository educationRepository;

    @Autowired
    public EducationService(EducationRepository educationRepository){
        this.educationRepository = educationRepository;
    }

    public Education addEducation (String applicantId, EducationRequest request){
        //Validate years
        if(request.getCurrent() == null) request.setCurrent(false);
        if(!request.getCurrent() && request.getToYear() != null && request.getToYear() < request.getFromYear()) {
            throw new IllegalArgumentException("toYear must be equal or greater than fromYear");
        }
        if(request.getGPA() != null && (request.getGPA() < 0 || request.getGPA() > 4)){
            throw new IllegalArgumentException("GPA must be between 0 and 4");
        }

        Education e = new Education();
        e.setApplicantId(applicantId);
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

    public void deleteEducation(String applicantId, String educationId){
        Education e = educationRepository.findById(educationId)
                .orElseThrow(() -> new IllegalArgumentException("Education not found"));

        if(!e.getApplicantId().equals(applicantId)) {
            throw new SecurityException("Not allowed to delete another user's education");
        }
        educationRepository.deleteById(educationId);
    }

    public List<Education> listForApplicant (String applicantId){
        return educationRepository.findByApplicantIdOrderByFromYearDesc(applicantId);
    }

}
