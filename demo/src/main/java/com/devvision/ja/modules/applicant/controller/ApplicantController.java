package com.devvision.ja.modules.applicant.controller;


import com.devvision.ja.modules.applicant.model.Applicant;
import jakarta.validation.Valid;
import com.devvision.ja.modules.applicant.dto.ApplicantDTO;
import com.devvision.ja.modules.applicant.dto.ApplicantRequest;
import com.devvision.ja.modules.applicant.service.ApplicantProfile;
import com.devvision.ja.modules.applicant.service.ApplicantService;
import com.devvision.ja.modules.applicant.service.EducationService;
import com.devvision.ja.modules.applicant.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;



import java.security.Principal;

@RestController
@RequestMapping("/applicants")
public class ApplicantController {

    private final ApplicantService applicantService;
    private final EducationService educationService;
    private final ExperienceService experienceService;
    private final ApplicantProfile assembler;

    @Autowired
    public ApplicantController(ApplicantService applicantService,
                               EducationService educationService,
                               ExperienceService experienceService,
                               ApplicantProfile assembler) {
        this.applicantService = applicantService;
        this.educationService = educationService;
        this.experienceService = experienceService;
        this.assembler = assembler;
    }

    //POST
    @PostMapping("/add")
    public ResponseEntity<Applicant> addApplicant(@Valid @RequestBody ApplicantRequest request){
        Applicant saved = applicantService.addApplicant(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET
    @GetMapping("/get/email/{email}")
    public ResponseEntity<ApplicantDTO> getProfileByEmail(@PathVariable String email) {
        ApplicantDTO profile = applicantService.getApplicantProfileByEmail(email);
        return ResponseEntity.ok(profile);
    }

    // PUT
    @PutMapping("/profile/{email}")
    public ResponseEntity<ApplicantDTO> updateProfile(@PathVariable String email, @Valid @RequestBody ApplicantRequest request){
        return ResponseEntity.ok(applicantService.updateProfile(email,request));
    }

    // PUT /applicant/location - example to update just country (or other location-related fields)
    @PutMapping("/location")
    public ResponseEntity<?> changeLocation(@AuthenticationPrincipal Principal principal,
                                            @RequestParam String country,
                                            @RequestParam(required = false) String city,
                                            @RequestParam(required = false) String address) {
        String applicantId = principal.getName();
        ApplicantRequest req = new ApplicantRequest();
        req.setCountry(country);
        req.setCity(city);
        req.setStressAddress(address);
        applicantService.updateProfile(applicantId, req);
        return ResponseEntity.ok().build();
    }


}