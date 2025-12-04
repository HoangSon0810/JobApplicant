package com.devvision.ja.modules.applicant.service;


import lombok.RequiredArgsConstructor;


import com.devvision.ja.modules.applicant.dto.ApplicantDTO;
import com.devvision.ja.modules.applicant.dto.ApplicantRequest;
import com.devvision.ja.modules.applicant.model.Applicant;
import com.devvision.ja.modules.applicant.model.Education;
import com.devvision.ja.modules.applicant.model.Experience;
import com.devvision.ja.modules.applicant.repository.ApplicantRepository;
import com.devvision.ja.modules.applicant.repository.EducationRepository;
import com.devvision.ja.modules.applicant.repository.ExperienceRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;




import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicantService {
    private final ApplicantRepository applicantRepository;
    private final PasswordEncoder passwordEncoder;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final ApplicantProfile applicantProfile;


    public Optional<Applicant> getById(String id){
        return applicantRepository.findById(id);
    }

    //GET profile
    public ApplicantDTO getProfileByEmail (String email){
        Applicant applicant = applicantRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Applicant not found" + email));

        List<Education> educations = educationRepository.findByApplicantId(applicant.getId());
        List<Experience> experiences = experienceRepository.findByApplicantId(applicant.getId());

        return applicantProfile.assemble(applicant,educations,experiences);
    }

    //UPDATE
    public ApplicantDTO updateProfile(String email, ApplicantRequest update){
        Applicant a = applicantRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("Applicant not found"));

        //Only update fields that are not null/empty
        if(update.getPhone() != null) a.setPhone(update.getPhone());
        if(update.getAddress() != null) a.setAddress(update.getAddress());
        if(update.getCity() != null) a.setCity(update.getCity());
        if(update.getCountry() != null) a.setCountry(update.getCountry());
        if(update.getObjectiveSummary() != null) a.setObjectiveSummary(update.getObjectiveSummary());

        //Email update (with uniqueness check)
        if(update.getEmail() != null && !update.getEmail().equals(a.getEmail())){
            if(applicantRepository.existsByEmail(update.getEmail())){
                throw new RuntimeException("Email already exists");
            }
            a.setEmail(update.getEmail());
        }

        //Password update (only if provided)
        if(update.getPassword() != null && !update.getPassword().isBlank()) {
            a.setPassword(passwordEncoder.encode(update.getPassword()));
        }

        a.setUpdatedAt(Instant.now());
        applicantRepository.save(a);

        //Return fresh full profile
        List<Education> educations = educationRepository.findByApplicantId(a.getId());
        List<Experience> experiences = experienceRepository.findByApplicantId(a.getId());
        return applicantProfile.assemble(a, educations, experiences);
    }
}
