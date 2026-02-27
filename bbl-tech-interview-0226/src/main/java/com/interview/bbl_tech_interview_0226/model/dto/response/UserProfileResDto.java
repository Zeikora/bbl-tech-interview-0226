package com.interview.bbl_tech_interview_0226.model.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.URL;

@Data
@Accessors(chain = true)
public class UserProfileResDto {

    @NotBlank
    private long id;

    @NotBlank
    private String name;

    @NotBlank
    private String username;

    // ref https://www.baeldung.com/java-email-validation-regex
    @NotBlank
    @Pattern(regexp = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$")
    private String email;

    @Size(max = 10)
    @Pattern(regexp = "^\\d{10}$")
    private String phone;

    @URL
    private String website;
}
