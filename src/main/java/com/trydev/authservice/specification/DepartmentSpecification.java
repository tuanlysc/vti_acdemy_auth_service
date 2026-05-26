package com.trydev.authservice.specification;

import com.trydev.authservice.entity.Department;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;

public class DepartmentSpecification {
    public static Specification<Department> hasName(String name) {
        return (root, query, cb) ->{
            if (name== null || name.isBlank()) return null;
            return cb.like(cb.lower(root.get("name")), "%"+name.toLowerCase()+"%");
        };
    }

    public static Specification<Department> hasFromDate(Instant from) {
        return (root, query, cb) ->{
            if (from == null) return cb.conjunction();
            return cb.greaterThanOrEqualTo(root.get("createDate"), from);
        };
    }

    public static Specification<Department> hasToDate(Instant to) {
        return (root, query, cb) ->{
            if (to == null) return cb.conjunction();
            return cb.lessThanOrEqualTo(root.get("createDate"), to);
        };
    }
}
