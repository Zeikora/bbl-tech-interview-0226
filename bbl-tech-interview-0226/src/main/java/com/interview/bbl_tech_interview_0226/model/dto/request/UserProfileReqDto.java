package com.interview.bbl_tech_interview_0226.model.dto.request;

import com.interview.bbl_tech_interview_0226.model.db.UserProfileEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.URL;

@Data
@Accessors(chain = true)
public class UserProfileReqDto {

    @NotBlank
    private String name;

    @NotBlank
    private String username;

    // ref https://www.baeldung.com/java-email-validation-regex
    @NotBlank
//    @Pattern(regexp = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$")
    @Email
    private String email;

    @Size(max = 10)
    @Pattern(regexp = "^\\d{10}$")
    private String phone;

    @URL
    private String website;

    public static UserProfileEntity toEntity(UserProfileReqDto dto) {
        return UserProfileEntity.builder()
                .name(dto.getName())
                .username(dto.getUsername())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .website(dto.getWebsite())
                .build();
    }
}
