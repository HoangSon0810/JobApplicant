package auth.service;

import applicant.model.Applicant;
import applicant.repository.ApplicantRepository;
import auth.dto.LoginRequest;
import auth.dto.LoginResponse;
import common.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final ApplicantRepository applicantRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    public LoginService(ApplicantRepository applicantRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider jwtTokenProvider,
                       AuthenticationManager authenticationManager) {
        this.applicantRepository = applicantRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.authenticationManager = authenticationManager;
    }

    public LoginResponse login(LoginRequest loginRequest) {
        // Find user by email
        Applicant applicant = applicantRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        // Check if user is activated
        if (!applicant.getIsActivated()) {
            throw new DisabledException("Account is not activated");
        }

        // Verify password
        if (!passwordEncoder.matches(loginRequest.getPassword(), applicant.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        // Authenticate using Spring Security
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );
        } catch (AuthenticationException e) {
            throw new BadCredentialsException("Invalid email or password");
        }

        // Generate JWT token
        String role = "USER"; // Default role
        String token = jwtTokenProvider.generateToken(applicant.getId(), applicant.getEmail(), role);
        
        // Build and return response
        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresIn(jwtTokenProvider.getExpirationSeconds())
                .userId(applicant.getId())
                .role(role)
                .build();
    }
}
