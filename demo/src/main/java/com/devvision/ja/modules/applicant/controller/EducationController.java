package com.devvision.ja.modules.applicant.controller;


import com.devvision.ja.modules.applicant.dto.EducationRequest;
import com.devvision.ja.modules.applicant.model.Education;
import com.devvision.ja.modules.applicant.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/applicant/education")
public class EducationController {

    private final EducationService educationService;

    @Autowired
    public EducationController(EducationService educationService){
        this.educationService = educationService;
    }

    @PostMapping
    public ResponseEntity<Education> addEducation(@AuthenticationPrincipal Principal principal,
                                                  @Validated @RequestBody EducationRequest request){
        String applicantId = principal.getName();
        Education e = educationService.addEducation(request);
        return ResponseEntity.ok(e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEducation(@AuthenticationPrincipal Principal principal,
                                             @PathVariable String id){
        String applicantId = principal.getName();
        educationService.deleteEducationByApplicant(applicantId, id);
        return ResponseEntity.noContent().build();
    }
}

