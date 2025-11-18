package com.TASK1.restapi.Employee.Service;

import com.TASK1.restapi.Employee.Entity.Employee;
import java.util.List;
import java.util.Map;

public interface EmployeeService {
    List<Employee> getAllEmployees(Long deptId, String[] sortByParams, String globalOrder);
    Employee getEmployeeById(Long id);
    Employee addEmployee(Employee employee, Long deptId);
    Employee updateEmployee(Long id, Employee newEmployee);
    Employee patchEmployee(Long id, Map<String, Object> updates);
    void deleteEmployee(Long id);
}
