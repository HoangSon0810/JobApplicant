package controller;

import dto.ApplicantResponseDTO;
import dto.ApplicantUpdateRequest;
import jakarta.validation.Valid;
import model.Applicant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import service.ApplicantProfile;
import service.ApplicantService;
import service.EducationService;
import service.ExperienceService;

import java.security.Principal;

@RestController
@RequestMapping("/api/applicants")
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

    // GET
    @GetMapping("/profile/{email}")
    public ResponseEntity<ApplicantResponseDTO> getProfile(@PathVariable String email) {
        // This assumes principal.getName() returns applicantId. Adapt to your auth.
        return ResponseEntity.ok(applicantService.getProfileByEmail(email));
    }

    // PUT
    @PutMapping("/profile/{email}")
    public ResponseEntity<ApplicantResponseDTO> updateProfile(@PathVariable String email, @Valid @RequestBody ApplicantUpdateRequest request){
        return ResponseEntity.ok(applicantService.updateProfile(email,request));
    }

    // PUT /applicant/location - example to update just country (or other location-related fields)
    @PutMapping("/location")
    public ResponseEntity<?> changeLocation(@AuthenticationPrincipal Principal principal,
                                            @RequestParam String country,
                                            @RequestParam(required = false) String city,
                                            @RequestParam(required = false) String address) {
        String applicantId = principal.getName();
        ApplicantUpdateRequest req = new ApplicantUpdateRequest();
        req.setCountry(country);
        req.setCity(city);
        req.setAddress(address);
        applicantService.updateProfile(applicantId, req);
        return ResponseEntity.ok().build();
    }

    // GET /applicant/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApplicantResponseDTO> getById(@PathVariable String id) {
        Applicant a = applicantService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("Applicant not found"));
        return ResponseEntity.ok(assembler.assemble(a,
                educationService.listForApplicant(id),
                experienceService.listForApplicant(id)));
    }
}