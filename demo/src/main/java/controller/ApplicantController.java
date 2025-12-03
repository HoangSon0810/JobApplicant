package controller;

import dto.ApplicantResponseDTO;
import dto.ApplicantUpdateRequest;
import model.Applicant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.ApplicantProfile;
import service.ApplicantService;
import service.EducationService;
import service.ExperienceService;

import java.security.Principal;

@RestController
@RequestMapping("/applicant")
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

    // GET /applicant/me
    @GetMapping("/me")
    public ResponseEntity<ApplicantResponseDTO> me(@AuthenticationPrincipal Principal principal) {
        // This assumes principal.getName() returns applicantId. Adapt to your auth.
        String applicantId = principal.getName();
        Applicant a = applicantService.getById(applicantId)
                .orElseThrow(() -> new IllegalArgumentException("Applicant not found"));
        return ResponseEntity.ok(assembler.assemble(a,
                educationService.listForApplicant(applicantId),
                experienceService.listForApplicant(applicantId)));
    }

    // PUT /applicant/update
    @PutMapping("/update")
    public ResponseEntity<?> update(@AuthenticationPrincipal Principal principal,
                                    @Validated @RequestBody ApplicantUpdateRequest req) {
        String applicantId = principal.getName();
        Applicant updated = applicantService.updateProfile(applicantId, req);
        return ResponseEntity.ok().build();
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