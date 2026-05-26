package com.trydev.authservice.specification;

import com.trydev.authservice.constant.RoleEnum;
import com.trydev.authservice.entity.User;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class UserSpecification {
    public static Specification<User> hasUserName(String username) {
        return (root, query, cb) -> {
            if(username == null || username.isBlank()) return null;
            return cb.like(root.get("username"), "%"+username+"%");
        };
    }

    public static Specification<User> hasFirstName(String firstName) {
        return (root, query, cb) -> {
            if(firstName == null || firstName.isBlank()) return null;
            return cb.like(root.get("firstName"), "%"+firstName+"%");
        };
    }

    public static Specification<User> hasLastName(String lastName) {
        return (root, query, cb) -> {
            if(lastName == null || lastName.isBlank()) return null;
            return cb.like(root.get("lastName"), "%"+lastName+"%");
        };
    }

    public static Specification<User> hasRole(RoleEnum role) {
        return (root, query, cb) -> {
            if(role == null) return null;
            return cb.equal(root.get("role"), role);
        };
    }

//    public static Specification<User> hasName(String name) {
//        return (root, query, cb) -> {
//            if(!StringUtils.hasText(name)) return null;
//            String pattern = "%"+name.toLowerCase()+"%";
//
//            return cb.or(
//                    cb.like(cb.lower(root.get("firstName")), pattern),
//                    cb.like(cb.lower(root.get("lastName")), pattern),
//                    cb.like(cb.lower(cb.concat(cb.concat(root.get("firstName"), " "), root.get("lastName")))
//                            , pattern)
//            );
//        };
//    }

}
