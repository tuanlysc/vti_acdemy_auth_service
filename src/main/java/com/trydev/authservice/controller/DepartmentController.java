package com.trydev.authservice.controller;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.trydev.authservice.dto.request.DepartmentCreatorRequest;
import com.trydev.authservice.dto.request.DepartmentFilterRequest;
import com.trydev.authservice.dto.request.DepartmentUpdateRequest;
import com.trydev.authservice.dto.response.ApiResponse;
import com.trydev.authservice.dto.response.DepartmentResponse;
import com.trydev.authservice.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> getAllDepartments() {
        return ResponseEntity.ok(ApiResponse.<List<DepartmentResponse>>builder()
                .data(departmentService.getAllDepartments())
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getDepartmentById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(ApiResponse.<DepartmentResponse>builder()
                .data(departmentService.getDepartmentById(id))
                .build());
    }

//    @GetMapping("/search")
//    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> searchDepartments(
//            @RequestParam(value = "name", required = false) String name,
//            @JsonFormat(pattern = "dd-MM-yyyy")
//            @RequestParam(value = "from", required = false) Instant from,
//            @JsonFormat(pattern = "dd-MM-yyyy")
//            @RequestParam(value = "to", required = false) Instant to
//    ) {
//        return ResponseEntity.ok(
//                ApiResponse.<List<DepartmentResponse>>builder()
//                        .data(departmentService.searchDepartments(name, from, to))
//                        .build()
//        );
//    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> searchDepartments(DepartmentFilterRequest request) {
        return ResponseEntity.ok(
                ApiResponse.<List<DepartmentResponse>>builder()
                        .data(departmentService.search(request))
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentResponse>> createDepartment(@RequestBody @Valid DepartmentCreatorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<DepartmentResponse>builder()
                        .code(HttpStatus.CREATED.value())
                        .data(departmentService.createDepartment(request))
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> updateDepartment(@PathVariable("id") Integer id,@RequestBody @Valid DepartmentUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.<DepartmentResponse>builder()
                .data(departmentService.updateDepartment(id, request))
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDepartment(@PathVariable Integer id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(ApiResponse.<String>builder()
                        .code(HttpStatus.NO_CONTENT.value())
                        .message("Department deleted")
                        .build());
    }
}
