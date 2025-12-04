package com.devvision.ja.modules.applicant.service;


import com.devvision.ja.modules.applicant.dto.ApplicantSkillRequest;
import com.devvision.ja.modules.applicant.model.ApplicantSkill;
import com.devvision.ja.modules.applicant.repository.ApplicantSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.Optional;

@Service
public class ApplicantSkillService {

    private final ApplicantSkillRepository skillRepository;

    @Autowired
    public ApplicantSkillService(ApplicantSkillRepository skillRepository){
        this.skillRepository = skillRepository;
    }

    //CREATE
    public ApplicantSkill addSkill (ApplicantSkillRequest request){
        ApplicantSkill skill = ApplicantSkill.builder()
                .skillName(request.getSkillName().trim().toLowerCase())
                .proficiency(request.getProficiency())
                .yearsOfExperience(request.getYearsOfExperience())
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
        return skillRepository.save(skill);
    }

    //UPDATE
    public ApplicantSkill updateSkill(String applicantId, String skillId, ApplicantSkillRequest request){
        ApplicantSkill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new IllegalArgumentException("Skill cant be found"));

        if(!skill.getApplicantId().equals(applicantId)){
            throw new SecurityException("Cant update another user's skill");
        }

        skill.setSkillName(request.getSkillName().trim());
        skill.setProficiency(request.getProficiency());
        skill.setYearsOfExperience(request.getYearsOfExperience());
        skill.setUpdatedAt(Instant.now());
        return skillRepository.save(skill);
    }
    //GET
    public Optional<ApplicantSkill> getApplicantSkill (String applicantId){
        return skillRepository.findByApplicantId(applicantId);
    }

    //DELETE
    public void deleteSkillByApplicant(String applicantId, String skillId){
        ApplicantSkill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new IllegalArgumentException("Skill not found"));

        if(!skill.getApplicantId().equals(applicantId)){
            throw new SecurityException("Cant delete another applicant's Skill");
        }
        skillRepository.deleteById(skillId);
    }
}
