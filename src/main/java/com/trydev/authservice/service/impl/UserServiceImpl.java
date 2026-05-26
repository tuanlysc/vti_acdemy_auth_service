package com.trydev.authservice.service.impl;

import com.trydev.authservice.constant.RoleEnum;
import com.trydev.authservice.dto.request.UserCreatorRequest;
import com.trydev.authservice.dto.request.UserFilterRequest;
import com.trydev.authservice.dto.request.UserUpdateRequest;
import com.trydev.authservice.dto.response.UserResponse;
import com.trydev.authservice.entity.Department;
import com.trydev.authservice.entity.User;
import com.trydev.authservice.exception.ApplicationException;
import com.trydev.authservice.exception.ErrorCode;
import com.trydev.authservice.mapper.UserMapper;
import com.trydev.authservice.repository.DepartmentRepository;
import com.trydev.authservice.repository.UserRepository;
import com.trydev.authservice.service.UserService;
import com.trydev.authservice.specification.UserSpecification;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    UserRepository userRepository;
    UserMapper userMapper;
    DepartmentRepository departmentRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toUserResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> findByName(String name) {
        return userRepository.searchByName(name).stream().map(userMapper::toUserResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse findById(Integer id) {
        return userMapper.toUserResponse(userRepository.findById(id).orElseThrow(
                () -> new ApplicationException("User with id " + id + " not found", ErrorCode.USER_NOT_FOUND)
        ));
    }

    @Override
    @Transactional
    public UserResponse createUser(UserCreatorRequest request) {
        User user = userMapper.toUser(request);

        Department department = departmentRepository.findById(request.getDepartmentId()).orElseThrow(
                () -> new ApplicationException("Department with id " + request.getDepartmentId() + " not found", ErrorCode.DEPARTMENT_NOT_FOUND)
        );
        user.setDepartment(department);

        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    @Transactional
    public UserResponse updateUser(Integer id, UserUpdateRequest request) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new ApplicationException("User with id " + id + " not found", ErrorCode.USER_NOT_FOUND)
        );
        userMapper.updateUser(user, request);

        Department department = departmentRepository.findById(request.getDepartmentId()).orElseThrow(
                () -> new ApplicationException("Department with id " + request.getDepartmentId() + " not found", ErrorCode.DEPARTMENT_NOT_FOUND)
        );
        user.setDepartment(department);

        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    @Transactional
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> searchUsers(String username, String name, String role) {
        RoleEnum roleEnum = null;
        if (role != null && !role.isBlank()) {
            try{
                roleEnum = RoleEnum.valueOf(role.trim().toUpperCase());
            }catch (IllegalArgumentException e){
                throw new ApplicationException(ErrorCode.ROLE_INVALID);
            }
        }
        return userRepository.searchUsers1(username, name, roleEnum).stream().map(userMapper::toUserResponse).toList();
    }

    @Override
    public List<UserResponse> searchUsersForDepartment(String name) {
        return userRepository.searchUsersForDepartment(name).stream().map(userMapper::toUserResponse).toList();
    }

    @Override
    public List<UserResponse> search(UserFilterRequest request) {
        String username = request.getUsername();
        String firstName = request.getFirstName();
        String lastName = request.getLastName();
        RoleEnum roleEnum = null;
        String role = request.getRole();
        if(role != null && !role.isBlank()){
            try {
                roleEnum = RoleEnum.valueOf(request.getRole().trim().toUpperCase());
            }catch (IllegalArgumentException e){
                throw new ApplicationException(ErrorCode.ROLE_INVALID);
            }
        }

        Specification<User> spec = Specification
                .where(UserSpecification.hasUserName(username))
                .and(UserSpecification.hasFirstName(firstName))
                .and(UserSpecification.hasLastName(lastName))
                .and(UserSpecification.hasRole(roleEnum));
        return userRepository.findAll(spec).stream().map(userMapper::toUserResponse).toList();
    }
}
