package controller;

import dto.ResumeDTO;
import model.Resume;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.ResumeService;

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

    @GetMapping
    public ResponseEntity<ResumeDTO> getResume
}
