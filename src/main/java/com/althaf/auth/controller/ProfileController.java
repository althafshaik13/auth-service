package com.althaf.auth.controller;

import com.althaf.auth.dto.UserProfileResponse;
import com.althaf.auth.entity.UserProfile;
import com.althaf.auth.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProfileController {

    private final UserProfileRepository userProfileRepository;

    @GetMapping("/profile/me")
    public ResponseEntity<UserProfileResponse> getMyProfile(@AuthenticationPrincipal Jwt jwt) {
        UserProfile p = userProfileRepository.findByKeycloakUserId(jwt.getSubject())
            .orElseThrow(() -> new RuntimeException("Profile not found"));
        return ResponseEntity.ok(toResponse(p));
    }

    @GetMapping("/doctor/dashboard")
    @PreAuthorize("hasRole('DOCTOR')")
    public ResponseEntity<String> doctorDashboard(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok("Welcome Doctor: " + jwt.getClaimAsString("email"));
    }

    @GetMapping("/admin/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserProfileResponse>> listAllUsers() {
        return ResponseEntity.ok(userProfileRepository.findAll().stream().map(this::toResponse).toList());
    }

    @PutMapping("/admin/users/{userId}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserProfileResponse> updateRole(@PathVariable String userId, @RequestParam String role) {
        UserProfile user = userProfileRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        user.setRole(role);
        return ResponseEntity.ok(toResponse(userProfileRepository.save(user)));
    }

    @GetMapping("/public/health")
    public ResponseEntity<String> health() { return ResponseEntity.ok("Auth Service is running"); }

    private UserProfileResponse toResponse(UserProfile p) {
        return UserProfileResponse.builder().id(p.getId()).email(p.getEmail())
            .fullName(p.getFullName()).role(p.getRole()).active(p.isActive()).build();
    }
}
