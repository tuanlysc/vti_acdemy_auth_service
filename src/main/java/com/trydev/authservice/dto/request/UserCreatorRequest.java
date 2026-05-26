package com.trydev.authservice.dto.request;

import com.trydev.authservice.constant.RoleEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreatorRequest {
    @NotBlank
    @Size(min = 2, message = "username must ")
    String username;
    @NotBlank
    @Size(min = 6, message = "password ...")
    String password;
    @NotBlank
    String firstName;
    @NotBlank
    String lastName;
    @NotNull
    RoleEnum role;

    Integer departmentId;
}
