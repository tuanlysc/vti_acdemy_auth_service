package com.trydev.authservice.dto.response;

import com.trydev.authservice.constant.RoleEnum;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDepartResponse {
    Integer id;
    String username;
    String firstName;
    String lastName;
    RoleEnum role;
}
