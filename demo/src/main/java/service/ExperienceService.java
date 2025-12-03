package service;

import dto.ExperienceRequest;
import model.Experience;
import org.springframework.stereotype.Service;
import repository.ExperienceRepository;


import java.time.Instant;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final DateTimeFormatter MM_YYYY = DateTimeFormatter.ofPattern("MM_YYYY", Locale.ENGLISH);

    public ExperienceService(ExperienceRepository experienceRepository){
        this.experienceRepository = experienceRepository;
    }

    private YearMonth parseYearMonth(String mmYYYY){
        if(mmYYYY == null) return null;
        try{
            return YearMonth.parse(mmYYYY,MM_YYYY);
        } catch (DateTimeParseException e){
            throw new IllegalArgumentException("Date must be in MM-yyyy format" + mmYYYY);
        }
    }

    public Experience addExperience(String applicantId, ExperienceRequest request){
        //Parse and valid dates
        YearMonth from = parseYearMonth(request.getFromMonthYear());
        YearMonth to = parseYearMonth(request.getToMonthYear());

        if(from == null){
            throw new IllegalArgumentException("fromMonthYear is required and must be MM-yyyy");
        }
        if(to == null){
            throw new IllegalArgumentException("toMonthYear is required for completed work experience and must be MM-yyyy");
        }

        //Ensure to >= from (completed after or same month)
        if(to.isBefore(from)){
            throw new IllegalArgumentException("toMonthYear must be the same or after fromMonthYear");
        }

        YearMonth now = YearMonth.now();
        if(to.isAfter(now)){
            throw new IllegalArgumentException("toMonthYear cannot be in the future for completed work experience");
        }

        Experience e = new Experience();
        e.setApplicantId(applicantId);
        e.setJobTitle(request.getJobTitle());
        e.setCompanyName(request.getCompanyName());
        e.setFromMonthYear(request.getFromMonthYear());
        e.setToMonthYear(request.getToMonthYear());
        e.setJobDescription(request.getJobDescription());
        e.setCreatedAt(Instant.now());
        e.setUpdatedAt(Instant.now());

        return experienceRepository.save(e);
    }

    public void deleteExperience(String applicantId, String experienceId){
        Experience e = experienceRepository.findById(experienceId)
                .orElseThrow(() -> new IllegalArgumentException("Cant find work experience"));
        if(!e.getApplicantId().equals(applicantId)){
            throw new SecurityException("Not allowed to delete another user's experience");
        }
        experienceRepository.deleteById(experienceId);
    }

    public List<Experience> listForApplicant(String applicantId){
        return experienceRepository.findByApplicantIdOrderByFromMonthYearDesc(applicantId);
    }
}
