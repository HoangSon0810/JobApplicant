//DONE

package com.devvision.ja.modules.applicant.service;



import com.devvision.ja.modules.applicant.dto.ResumeDTO;
import com.devvision.ja.modules.applicant.model.Resume;
import com.devvision.ja.modules.applicant.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final EducationService educationService;
    private final ExperienceService experienceService;

    @Autowired
    public ResumeService(ResumeRepository resumeRepository, EducationService educationService, ExperienceService experienceService){
        this.resumeRepository = resumeRepository;
        this.educationService = educationService;
        this.experienceService = experienceService;
    }

    //CREATE
    public Resume addResume(ResumeDTO request){
        Resume r = new Resume();
        r.setHeadline(request.getHeadline());
        r.setObjective(request.getObjective());
        r.setSkills(request.getSkills());
        r.setCertifications(request.getCertifications());
        r.setCreatedAt(Instant.now());
        r.setUpdatedAt(Instant.now());

        return resumeRepository.save(r);
    }

    //UPDATE
    public Resume updateResume(String applicantId, String resumeId, ResumeDTO request){
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new IllegalArgumentException("Resume cant be found with id: " + resumeId));

        //Security check
        if(!resume.getApplicantId().equals(applicantId)){
            throw new SecurityException("Cant update another applicant's resume");
        }

        //Update fields
        resume.setHeadline(request.getHeadline());
        resume.setObjective(request.getObjective());
        resume.setSkills(request.getSkills());
        resume.setUpdatedAt(Instant.now());

        return resumeRepository.save(resume);
    }

    //DELETE feature applicant
    public void deleteResumeByApplicant(String applicantId, String resumeId){
        Resume r = resumeRepository.findById(applicantId)
                .orElseThrow(() -> new IllegalArgumentException("Cant find applicant with id: " + applicantId));

        if(!r.getApplicantId().equals(applicantId)){
            throw new SecurityException("Cant delete another applicant's resume");
        }
        resumeRepository.deleteByResumeId(resumeId);
    }

    //GET
    public List<ResumeDTO> getResumeByApplicantId(String applicantId){
        return resumeRepository.findByApplicantId(applicantId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private ResumeDTO toDTO(Resume resume){
        ResumeDTO resumeDTO = new ResumeDTO();
        resumeDTO.setResumeId(resume.getResumeId());
        resumeDTO.setHeadline(resume.getHeadline());
        resumeDTO.setObjective(resume.getObjective());
        resumeDTO.setEducation(
                resume.getEducationList().stream()
                        .map(educationService::toDTO)
                        .collect(Collectors.toList())
        );
        resumeDTO.setExperience(
                resume.getExperienceList().stream()
                        .map(experienceService::toDTO)
                        .collect(Collectors.toList())
        );
        resumeDTO.setSkills(resume.getSkills());
        resumeDTO.setCertifications(resume.getCertifications());

        return resumeDTO;
    }


}
