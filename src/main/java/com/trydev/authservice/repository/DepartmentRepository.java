package com.trydev.authservice.repository;

import com.trydev.authservice.entity.Department;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Integer>, JpaSpecificationExecutor<Department> {

    @Query("select d from Department d " +
            "where (:name is null or d.name like %:name%)" +
            "and (:fromDate is null or d.createDate >= :fromDate)" +
            "and (:toDate is null or d.createDate <= :toDate)")
    List<Department> searchDepartments(
            @Param("name") String name,
            @Param("fromDate") Instant fromDate,
            @Param("toDate") Instant toDate
    );

    @EntityGraph(attributePaths = "users")
    List<Department> findAll();
//


}
