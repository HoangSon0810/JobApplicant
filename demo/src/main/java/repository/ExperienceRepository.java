package repository;

import model.Experience;
import org.springframework.data.mongodb.repository.MongoRepository;


import java.util.List;

public interface ExperienceRepository extends MongoRepository<Experience,String> {
    List<Experience> findByApplicantIdOrderByFromMonthYearDesc (String applicantId);

    List<Experience> findByApplicantId(String applicantId);
}
