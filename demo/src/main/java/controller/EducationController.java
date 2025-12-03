package controller;

import dto.EducationRequest;
import model.Education;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.EducationService;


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
        Education e = educationService.addEducation(applicantId, request);
        return ResponseEntity.ok(e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEducation(@AuthenticationPrincipal Principal principal,
                                             @PathVariable String id){
        String applicantId = principal.getName();
        educationService.deleteEducation(applicantId, id);
        return ResponseEntity.noContent().build();
    }
}

