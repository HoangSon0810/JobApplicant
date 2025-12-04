package com.devvision.ja.modules.applicant.repository;


import com.devvision.ja.modules.applicant.model.Experience;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceRepository extends MongoRepository<Experience,String> {
    List<Experience> findByApplicantIdOrderByFromMonthYearDesc (String applicantId);

    List<Experience> findByApplicantId(String applicantId);
}
