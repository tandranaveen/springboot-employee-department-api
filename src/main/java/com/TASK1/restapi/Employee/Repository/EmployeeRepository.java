package com.TASK1.restapi.Employee.Repository;

import com.TASK1.restapi.Employee.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;   
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentDeptId(Long deptId);

    
    List<Employee> findByDepartmentDeptId(Long deptId, Sort sort);

    List<Employee> findByDepartmentDeptName(String deptName);
}
