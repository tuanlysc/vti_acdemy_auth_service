package com.trydev.authservice.mapper;

import com.trydev.authservice.dto.request.UserCreatorRequest;
import com.trydev.authservice.dto.request.UserUpdateRequest;
import com.trydev.authservice.dto.response.UserResponse;
import com.trydev.authservice.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    UserResponse toUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    User toUser(UserCreatorRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    void updateUser(@MappingTarget User user, UserUpdateRequest request);
}
