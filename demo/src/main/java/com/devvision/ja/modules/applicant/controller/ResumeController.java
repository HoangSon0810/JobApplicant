package com.devvision.ja.modules.applicant.controller;


import com.devvision.ja.modules.applicant.dto.ResumeDTO;
import com.devvision.ja.modules.applicant.model.Resume;
import com.devvision.ja.modules.applicant.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/applicant/resume")
public class ResumeController {

    private final ResumeService resumeService;

    @Autowired
    public ResumeController(ResumeService resumeService){
        this.resumeService = resumeService;
    }

    @PostMapping
    public ResponseEntity<Resume> addResume(@Validated @RequestBody ResumeDTO request){
        Resume r = resumeService.addResume(request);
        return ResponseEntity.ok(r);
    }

}
