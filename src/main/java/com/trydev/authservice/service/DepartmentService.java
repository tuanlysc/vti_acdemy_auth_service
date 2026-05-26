package com.trydev.authservice.service;

import com.trydev.authservice.dto.request.DepartmentCreatorRequest;
import com.trydev.authservice.dto.request.DepartmentFilterRequest;
import com.trydev.authservice.dto.request.DepartmentUpdateRequest;
import com.trydev.authservice.dto.response.DepartmentResponse;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse getDepartmentById(Integer id);

    DepartmentResponse createDepartment(DepartmentCreatorRequest request);

    DepartmentResponse updateDepartment(Integer id, DepartmentUpdateRequest request);

    void deleteDepartment(Integer id);

    List<DepartmentResponse> searchDepartments(String name, Instant from, Instant to);

    List<DepartmentResponse> search(DepartmentFilterRequest request);


}
