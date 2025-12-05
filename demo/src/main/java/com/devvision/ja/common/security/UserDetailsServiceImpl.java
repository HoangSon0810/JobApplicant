package com.devvision.ja.common.security;

import com.devvision.ja.modules.applicant.model.Applicant;
import com.devvision.ja.modules.applicant.repository.ApplicantRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final ApplicantRepository applicantRepository;

    public UserDetailsServiceImpl(ApplicantRepository applicantRepository) {
        this.applicantRepository = applicantRepository;
    }

    //Function run automatically whenever call /auth/login to check
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Applicant applicant = applicantRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        if (!Boolean.TRUE.equals(applicant.getIsActivated())) {
            throw new UsernameNotFoundException("Account not activated");
        }

        return User.builder()
                .username(applicant.getEmail())
                .password(applicant.getPassword())
                .authorities("Role: " + applicant.getRole().name())  // or empty list
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}
