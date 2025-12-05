package com.devvision.ja.modules.applicant.repository;


import com.devvision.ja.modules.applicant.model.Applicant;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicantRepository extends MongoRepository<Applicant,String> {
    Optional<Applicant> findByEmail (String email);
    boolean existsByEmail (String email);
}
