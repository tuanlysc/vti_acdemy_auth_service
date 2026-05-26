package com.trydev.authservice.dto.response;

import com.trydev.authservice.constant.RoleEnum;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    Integer id;
    String username;
    String firstName;
    String lastName;
    RoleEnum role;
    DepartmentUserResponse department;
}
