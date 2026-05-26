package com.trydev.authservice.controller;

import com.trydev.authservice.dto.request.LoginRequest;
import com.trydev.authservice.dto.request.UserCreatorRequest;
import com.trydev.authservice.dto.request.UserFilterRequest;
import com.trydev.authservice.dto.request.UserUpdateRequest;
import com.trydev.authservice.dto.response.ApiResponse;
import com.trydev.authservice.dto.response.UserResponse;
import com.trydev.authservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<List<UserResponse>>> login(@RequestBody LoginRequest request) {
        return null;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.toPage(
                200,
                null,
                userService.findAll(pageable)

        ));
    }

    @GetMapping("/get-name")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUsersByName(@RequestParam String name) {
        return ResponseEntity.ok(ApiResponse.<List<UserResponse>>builder()
                .data(userService.findByName(name))
                .build());
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.<UserResponse>builder()
                .data(userService.findById(id))
                .build());
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserResponse>>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String role
    ) {
        return ResponseEntity.ok(ApiResponse.<List<UserResponse>>builder()
                .data(userService.searchUsers(username, name, role))
                .build());
    }

    @GetMapping("/search1")
    public ResponseEntity<ApiResponse<List<UserResponse>>> search(UserFilterRequest request) {
        return ResponseEntity.ok(ApiResponse.<List<UserResponse>>builder()
                .data(userService.search(request))
                .build());
    }

    @GetMapping("/depart")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUsersByDepartmentName(@RequestParam String name) {
        return ResponseEntity.ok(
                ApiResponse.<List<UserResponse>>builder()
                        .data(userService.searchUsersForDepartment(name))
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestBody @Valid UserCreatorRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<UserResponse>builder()
                        .data(userService.createUser(request))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable("id") Integer id,
            @RequestBody @Valid UserUpdateRequest request){
        return ResponseEntity.ok(ApiResponse.<UserResponse>builder()
                .data(userService.updateUser(id, request))
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable("id") Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
