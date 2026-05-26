package com.trydev.authservice.mapper;

import com.trydev.authservice.dto.request.DepartmentCreatorRequest;
import com.trydev.authservice.dto.request.DepartmentUpdateRequest;
import com.trydev.authservice.dto.response.DepartmentResponse;
import com.trydev.authservice.dto.response.DepartmentUserResponse;
import com.trydev.authservice.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring",
    uses = {UserMapper.class})
public interface DepartmentMapper {
    DepartmentResponse toResponse(Department department);

    Department toDepartment(DepartmentCreatorRequest request);

    void updateDepartment(@MappingTarget Department department, DepartmentUpdateRequest request);
}
