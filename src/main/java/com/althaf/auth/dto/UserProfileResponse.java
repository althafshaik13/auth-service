package com.althaf.auth.dto;
import lombok.Builder;
import lombok.Data;
@Data @Builder
public class UserProfileResponse {
    private String id, email, fullName, role;
    private boolean active;
}
