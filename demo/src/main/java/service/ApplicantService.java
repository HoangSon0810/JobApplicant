package service;

import dto.ApplicantUpdateRequest;
import model.Applicant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import repository.ApplicantRepository;


import java.util.Optional;

@Service
public class ApplicantService {
    private final ApplicantRepository applicantRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public ApplicantService(ApplicantRepository applicantRepository){
        this.applicantRepository = applicantRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Optional<Applicant> getById(String id){
        return applicantRepository.findById(id);
    }

    public Applicant updateProfile(String applicantId, ApplicantUpdateRequest update){
        Applicant a = applicantRepository.findById(applicantId)
                .orElseThrow(() -> new IllegalArgumentException("Applicant not found"));

        if(update.getEmail() != null && !update.getEmail().equals(a.getEmail())){
            //ensure unique email
            applicantRepository.findByEmail(update.getEmail()).ifPresent(existing ->{
                throw new IllegalArgumentException("Email already in use");
            });
            a.setEmail(update.getEmail());
        }

        if(update.getPassword() != null && !update.getPassword().isBlank()) {
            //hash password
            a.setPassword(passwordEncoder.encode(update.getPassword()));
        }

        a.setPhone(update.getPhone());
        a.setAddress(update.getAddress());
        a.setCity(update.getCity());
        a.setCountry(update.getCountry());
        a.setObjectiveSummary(update.getObjectiveSummary());

        return applicantRepository.save(a);
    }
}
