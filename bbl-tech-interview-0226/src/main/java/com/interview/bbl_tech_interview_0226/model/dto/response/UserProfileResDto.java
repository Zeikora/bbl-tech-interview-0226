package com.interview.bbl_tech_interview_0226.model.dto.response;

import com.interview.bbl_tech_interview_0226.model.db.UserProfileEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileResDto {

    private long id;

    private String name;

    private String username;

    private String email;

    private String phone;

    private String website;

    public static UserProfileResDto fromEntity(UserProfileEntity entity) {
        return UserProfileResDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .website(entity.getWebsite())
                .build();
    }
}
