package auth.controller;

import applicant.model.Applicant;
import applicant.repository.ApplicantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class TestUserSetup {

    @Bean
    CommandLineRunner createTestUser(ApplicantRepository applicantRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String testEmail = "test@example.com";
            
            // Check if test user already exists
            if (!applicantRepository.existsByEmail(testEmail)) {
                Applicant testUser = new Applicant();
                testUser.setEmail(testEmail);
                testUser.setPassword(passwordEncoder.encode("password123"));
                testUser.setIsActivated(true);
                testUser.setIsArchived(false);
                testUser.setPhone("1234567890");
                testUser.setAddress("123 Test Street");
                testUser.setCity("Test City");
                testUser.setCountry("Test Country");
                
                applicantRepository.save(testUser);
                System.out.println("✓ Test user created:");
                System.out.println("  Email: " + testEmail);
                System.out.println("  Password: password123");
                System.out.println("  ID: " + testUser.getId());
            } else {
                System.out.println("✓ Test user already exists: " + testEmail);
            }
        };
    }
}
