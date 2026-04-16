package com.althaf.auth.repository;
import com.althaf.auth.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface UserProfileRepository extends JpaRepository<UserProfile, String> {
    Optional<UserProfile> findByKeycloakUserId(String keycloakUserId);
    Optional<UserProfile> findByEmail(String email);
    List<UserProfile> findByRole(String role);
}
