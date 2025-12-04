package com.devvision.ja.modules.applicant.controller;


import com.devvision.ja.modules.applicant.dto.ExperienceRequest;
import com.devvision.ja.modules.applicant.model.Experience;
import com.devvision.ja.modules.applicant.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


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
    public ResponseEntity<Experience> addExperience(@Validated @RequestBody ExperienceRequest request){

        Experience e = experienceService.addExperience(request);
        return ResponseEntity.ok(e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExperience(@AuthenticationPrincipal Principal principal,
                                              @PathVariable String id){
        String applicantId = principal.getName();
        experienceService .deleteExperienceByApplicant(applicantId, id);
        return ResponseEntity.noContent().build();
    }
}

