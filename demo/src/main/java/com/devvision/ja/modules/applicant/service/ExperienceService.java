//DONE

package com.devvision.ja.modules.applicant.service;


import com.devvision.ja.modules.applicant.dto.ExperienceDTO;
import com.devvision.ja.modules.applicant.dto.ExperienceRequest;
import com.devvision.ja.modules.applicant.model.Experience;
import com.devvision.ja.modules.applicant.repository.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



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

    @Autowired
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

    //ADD
    public Experience addExperience(ExperienceRequest request){
        //Parse and valid dates
        YearMonth from = parseYearMonth(request.getFromMonthYear());
        YearMonth to = parseYearMonth(request.getToMonthYear());

        if(from == null){
            throw new IllegalArgumentException("fromMonthYear is required and must be MM-yyyy");
        }
        if(to!= null){
            if(to.isBefore(from)){
                throw new IllegalArgumentException("toMonthYear must be the same or after toFromYear");
            }
            if(to.isAfter(YearMonth.now())){
                throw new IllegalArgumentException("toMonthYear cant be in the future");
            }
        }

        Experience e = new Experience();
        e.setJobTitle(request.getJobTitle());
        e.setCompanyName(request.getCompanyName());
        e.setFromMonthYear(request.getFromMonthYear());
        e.setToMonthYear(request.getToMonthYear());
        e.setJobDescription(request.getJobDescription());
        e.setCreatedAt(Instant.now());
        e.setUpdatedAt(Instant.now());

        return experienceRepository.save(e);
    }

    //DELETE
    public void deleteExperienceByApplicant(String applicantId, String experienceId){
        Experience e = experienceRepository.findById(experienceId)
                .orElseThrow(() -> new IllegalArgumentException("Cant find work experience"));
        if(!e.getApplicantId().equals(applicantId)){
            throw new SecurityException("Not allowed to delete another user's experience");
        }
        experienceRepository.deleteById(experienceId);
    }


    //UPDATE
    public Experience updateExperience(String applicantId, String experienceId, ExperienceRequest request){
        Experience experience = experienceRepository.findById(experienceId)
                .orElseThrow(() -> new IllegalArgumentException("Experience cant be found with id: " + experienceId));

        //Security check
        if(!experience.getApplicantId().equals(applicantId)){
            throw new SecurityException("Not allowed to update another user's working experience");
        }

        YearMonth from = parseYearMonth(request.getFromMonthYear());
        YearMonth to = parseYearMonth(request.getToMonthYear());

        if(from == null){
            throw new IllegalArgumentException("fromMonthYear is required and must be in MM-yyyy format");
        }

        if(to != null){
            if(to.isBefore(from)){
                throw new IllegalArgumentException("toMonthYear must be the same or after fromMonthYear");
            }
            if(from.isAfter(YearMonth.now())){
                throw new IllegalArgumentException("toMonthYear cant be in the future");
            }
        }

        //Update fields
        experience.setJobTitle(request.getJobTitle());
        experience.setCompanyName(request.getCompanyName());
        experience.setFromMonthYear(request.getFromMonthYear());
        experience.setToMonthYear(request.getToMonthYear());
        experience.setJobDescription(request.getJobDescription());
        experience.setUpdatedAt(Instant.now());
        return experienceRepository.save(experience);
    }

    //GET
    public List<ExperienceDTO> getExperienceByApplicantId(String applicantId){
        return experienceRepository.findByApplicantIdOrderByFromMonthYearDesc(applicantId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ExperienceDTO toDTO(Experience experience){
        ExperienceDTO experienceDTO = new ExperienceDTO();
        experienceDTO.setId(experience.getId());
        experienceDTO.setJobTitle(experience.getJobTitle());
        experienceDTO.setCompanyName(experience.getCompanyName());
        experienceDTO.setFromMonthYear(experience.getFromMonthYear());
        experienceDTO.setToMonthYear(experience.getToMonthYear());
        experienceDTO.setJobDescription(experience.getJobDescription());
        return experienceDTO;
    }
}
