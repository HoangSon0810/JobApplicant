package com.devvision.ja.modules.applicant.repository;


import com.devvision.ja.modules.applicant.model.Education;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationRepository extends MongoRepository<Education,String> {
    List<Education> findByApplicantIdOrderByFromYearDesc (String applicantId);

    List<Education> findByApplicantId(String applicantId);
}
