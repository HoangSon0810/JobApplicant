package controller;

import dto.ExperienceRequest;
import model.Experience;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.ExperienceService;

import java.security.Principal;

@RestController
@RequestMapping("/applicant/experience")
public class ExperienceController {

    private final ExperienceService experienceService;

    @Autowired
    public ExperienceController(ExperienceService experienceService){
        this.experienceService = experienceService;
    }

    @PostMapping
    public ResponseEntity<Experience> addExperience(@AuthenticationPrincipal Principal principal,
                                                    @Validated @RequestBody ExperienceRequest request){
        String applicantId = principal.getName();
        Experience e = experienceService.addExperience(applicantId, request);
        return ResponseEntity.ok(e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExperience(@AuthenticationPrincipal Principal principal,
                                              @PathVariable String id){
        String applicantId = principal.getName();
        experienceService .deleteExperience(applicantId, id);
        return ResponseEntity.noContent().build();
    }
}

