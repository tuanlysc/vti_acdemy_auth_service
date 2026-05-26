package com.trydev.authservice.service;

import com.trydev.authservice.dto.request.UserCreatorRequest;
import com.trydev.authservice.dto.request.UserFilterRequest;
import com.trydev.authservice.dto.request.UserUpdateRequest;
import com.trydev.authservice.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    Page<UserResponse> findAll(Pageable pageable);

    List<UserResponse> findByName(String name);

    UserResponse findById(Integer id);

    UserResponse createUser(UserCreatorRequest request);

    UserResponse updateUser(Integer id, UserUpdateRequest request);

    void deleteUser(Integer id);

    List<UserResponse> searchUsers(String username, String name, String role);

    List<UserResponse> searchUsersForDepartment(String name);

    List<UserResponse> search(UserFilterRequest request);

}
