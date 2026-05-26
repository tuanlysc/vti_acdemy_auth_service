package com.trydev.authservice.repository;

import com.trydev.authservice.constant.RoleEnum;
import com.trydev.authservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<User> searchByName(String name);

    @EntityGraph(attributePaths = "department")
    List<User> findAll();

    @EntityGraph(attributePaths = "department")
    Page<User> findAll(Pageable pageable);

    @Query(value = "select * from users u " +
            "where (:username is null or u.username like %:username%)" +
            "and (:name is null" +
            "or lower(concat(u.first_name, ' ', u.last_name)) like lower(concat('%',:name,'%'))" +
            "or lower(u.first_name) like lower(concat('%',:name,'%'))" +
            "or lower(u.last_name) like lower(concat('%',:name,'%'))" +
            "and (:role is null or u.role = :role))", nativeQuery = true)
    List<User> searchUsers1(
            @Param("username") String username,
            @Param("name") String name,
            @Param("role") RoleEnum role
    );

    @Modifying
    @Transactional
    @Query("""
       UPDATE User u
       SET u.firstName = :firstName,
           u.lastName = :lastName
       WHERE u.id = :id
       """)
    int updateUser(
            @Param("id") Long id,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName
    );

    @Query("select u from User u " +
            "join u.department d " +
            "where (:name is null or d.name like %:name%)")
    List<User> searchUsersForDepartment(@Param("name") String name);

    User findByUsername(String username);
}
