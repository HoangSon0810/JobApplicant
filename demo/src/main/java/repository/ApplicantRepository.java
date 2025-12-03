package repository;

import model.Applicant;
import org.springframework.data.mongodb.repository.MongoRepository;


import java.util.Optional;

public interface ApplicantRepository extends MongoRepository<Applicant,String> {
    Optional<Applicant> findByEmail (String email);
    boolean existsByEmail (String email);
}
