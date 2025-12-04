package applicant.repository;

import applicant.model.Education;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationRepository extends MongoRepository<Education,String> {
    List<Education> findByApplicantIdOrderByFromYearDesc (String applicantId);

    List<Education> findByApplicantId(String applicantId);
}
