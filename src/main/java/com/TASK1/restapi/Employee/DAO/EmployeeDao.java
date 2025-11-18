package com.TASK1.restapi.Employee.DAO;

import com.TASK1.restapi.Employee.Entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeDao {
    List<Employee> retiveAllEmployees();                        
    Optional<Employee> retriveEmployee(Long id);
    List<Employee> retiveAllEmployees(String column, String order); 
    List<Employee> retiveByDepartment(Long deptId);
    List<Employee> retiveByDepartment(Long deptId, String column, String order);
}
