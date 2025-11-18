package com.TASK1.restapi.Department.Service;

import com.TASK1.restapi.Department.Entity.Department;
import java.util.List;
import java.util.Map;

public interface DepartmentService {
    List<Department> getAllDepartments();
    Department getDepartmentById(Long id);
    Department addDepartment(Department department);
    Department updateDepartment(Long id, Department newDepartment);
    Department patchDepartment(Long id, Map<String, Object> updates);
    void deleteDepartment(Long id);
}
