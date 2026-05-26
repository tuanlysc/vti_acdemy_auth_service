package com.trydev.authservice.service.impl;

import com.trydev.authservice.dto.request.DepartmentCreatorRequest;
import com.trydev.authservice.dto.request.DepartmentFilterRequest;
import com.trydev.authservice.dto.request.DepartmentUpdateRequest;
import com.trydev.authservice.dto.response.DepartmentResponse;
import com.trydev.authservice.entity.Department;
import com.trydev.authservice.exception.ApplicationException;
import com.trydev.authservice.exception.ErrorCode;
import com.trydev.authservice.mapper.DepartmentMapper;
import com.trydev.authservice.repository.DepartmentRepository;
import com.trydev.authservice.service.DepartmentService;
import com.trydev.authservice.specification.DepartmentSpecification;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DepartmentServiceImpl implements DepartmentService {
    DepartmentRepository departmentRepository;
    DepartmentMapper departmentMapper;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(departmentMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Integer id) {

        Department department = departmentRepository.findById(id).orElseThrow(
                () -> new ApplicationException(ErrorCode.DEPARTMENT_NOT_FOUND)
        );

        return DepartmentResponse.builder()
                .id(department.getId())
                .name(department.getName())
                .createDate(department.getCreateDate())
                .build();
    }

    @Override
    @Transactional
    public DepartmentResponse createDepartment(DepartmentCreatorRequest request) {
        var department = departmentRepository.save(Department.builder()
                .name(request.getName())
                .build());

        return DepartmentResponse.builder()
                .id(department.getId())
                .name(department.getName())
                .createDate(department.getCreateDate())
                .build();
    }

    @Override
    @Transactional
    public DepartmentResponse updateDepartment(Integer id, DepartmentUpdateRequest request) {

        Department department = departmentRepository.findById(id).orElseThrow(
                () -> new ApplicationException(ErrorCode.DEPARTMENT_NOT_FOUND)
        );
        department.setName(request.getName());
        departmentRepository.save(department);

        return DepartmentResponse.builder()
                .id(department.getId())
                .name(department.getName())
                .createDate(department.getCreateDate())
                .build();
    }

    @Override
    @Transactional
    public void deleteDepartment(Integer id) {
        departmentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> searchDepartments(String name, Instant from, Instant to) {
        return departmentRepository.searchDepartments(name, from, to).stream().map(departmentMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> search(DepartmentFilterRequest request) {
        String name = request.getName();
        Instant from = request.getFrom();
        Instant to = request.getTo();

        Specification<Department> spec = Specification
                .where(DepartmentSpecification.hasName(name))
                .and(DepartmentSpecification.hasFromDate(from))
                .and(DepartmentSpecification.hasToDate(to));
        return departmentRepository.findAll(spec).stream().map(departmentMapper::toResponse).toList();
    }
}
