package com.devvision.ja.modules.applicant.repository;


import com.devvision.ja.modules.applicant.model.ApplicantSkill;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicantSkillRepository extends MongoRepository<ApplicantSkill, String> {
    Optional<ApplicantSkill> findByApplicantId(String applicantId);
    List<ApplicantSkill> findByApplicantIdOrderByYearsOfExperienceDesc (String applicantId);
}
