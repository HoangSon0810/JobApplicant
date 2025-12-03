package repository;

import model.Education;
import org.springframework.data.mongodb.repository.MongoRepository;


import java.util.List;

public interface EducationRepository extends MongoRepository<Education,String> {
    List<Education> findByApplicantIdOrderByFromYearDesc (String applicantId);

    List<Education> findByApplicantId(String applicantId);
}
