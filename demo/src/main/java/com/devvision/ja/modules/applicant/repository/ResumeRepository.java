package com.devvision.ja.modules.applicant.repository;


import com.devvision.ja.modules.applicant.model.Resume;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ResumeRepository extends MongoRepository<Resume, String> {
    List<Resume> findByApplicantId(String applicantId);


    boolean existsByApplicantId(String applicantId);

    void deleteByResumeId(String resumeId);
}
