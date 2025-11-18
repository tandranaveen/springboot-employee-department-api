package com.TASK1.restapi.Department.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.TASK1.restapi.Department.Entity.Department;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByDeptName(String deptName);
}
