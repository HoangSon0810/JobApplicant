package com.devvision.ja.modules.applicant.service;


import com.devvision.ja.modules.applicant.dto.EducationDTO;
import com.devvision.ja.modules.applicant.dto.ExperienceDTO;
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
    private final EducationService educationService;
    private final ExperienceService experienceService;


    public Optional<Applicant> getById(String id){
        return applicantRepository.findById(id);
    }


    //GET profile
//    public ApplicantDTO getApplicantProfile(String applicantId, String educationId){
//        Applicant applicant = applicantRepository.findById(applicantId)
//                .orElseThrow(() -> new RuntimeException("Applicant not found with id: " + applicantId));
//
//        if(Boolean.FALSE.equals(applicant.getIsActivated())){
//            throw new RuntimeException("Account is not activated");
//        }
//
//        List<ExperienceDTO> experienceDTOS = experienceService.getExperienceByApplicantId(applicantId);
//
//        return ApplicantDTO.builder()
//                .id(applicant.getId())
//                .fullName(applicant.getFullName())
//                .email(applicant.getEmail())
//                .phone(applicant.getPhone())
//                .streetAddress(applicant.getStressAddress())
//                .city(applicant.getCity())
//                .country(applicant.getCountry())
//                .country(applicant.getCountry())
//                .profileImageUrl(applicant.getProfileImageUrl())
//                .educations(educations.stream()
//                        .map(this::))
//    }

    //UPDATE
    public ApplicantDTO updateProfile(String email, ApplicantRequest update){
        Applicant a = applicantRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("Applicant not found"));

        //Only update fields that are not null/empty
        if(update.getPhone() != null) a.setPhone(update.getPhone());
        if(update.getStressAddress() != null) a.setStressAddress(update.getStressAddress());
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

    //ADD: status: worked (applicable for Admin feature)
    public Applicant addApplicant(ApplicantDTO request){
        //Check emails is existed ?
        if(applicantRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already in use");
        }

        Applicant applicant = Applicant.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .stressAddress(request.getStreetAddress())
                .city(request.getCity())
                .country(request.getCountry())
                .role(request.getRole())
                .profileImageUrl(request.getProfileImageUrl())
                .objectiveSummary(request.getObjectiveSummary())
                .isActivated(true)
                .isArchived(false)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .educations(requ)
                .build();

        return applicantRepository.save(applicant);
    }

    //GET: status: worked
    public ApplicantDTO getApplicantProfileByEmail(String email){
        Applicant applicant = applicantRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Applicant not found with email: " + email));

        return ApplicantDTO.builder()
                .id(applicant.getId())
                .fullName(applicant.getFullName())
                .email(applicant.getEmail())
                .password(applicant.getPassword())
                .phone(applicant.getPhone())
                .streetAddress(applicant.getStressAddress())
                .city(applicant.getCity())
                .country(applicant.getCountry())
                .role(applicant.getRole())
                .objectiveSummary(applicant.getObjectiveSummary())
                .build();
    }

}
