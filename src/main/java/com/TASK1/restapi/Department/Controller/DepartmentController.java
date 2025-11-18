package com.TASK1.restapi.Department.Controller;

import com.TASK1.restapi.Department.Entity.Department;
import com.TASK1.restapi.Employee.Entity.Employee;
import com.TASK1.restapi.Employee.Repository.EmployeeRepository;
import com.TASK1.restapi.Department.Service.DepartmentService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    private final EmployeeRepository employeeRepo;

    public DepartmentController(DepartmentService departmentService, EmployeeRepository employeeRepo) {
        this.departmentService = departmentService;
        this.employeeRepo = employeeRepo;
    }

    @GetMapping	
    public ResponseEntity<List<Department>> getAllDepartments() {
        List<Department> all = departmentService.getAllDepartments();
        return ResponseEntity.ok(all);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartment(@PathVariable Long id) {
        Department dept = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(dept);
    }

    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        Department saved = departmentService.addDepartment(department);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id,
                                                       @RequestBody Department newDepartment) {
        Department updated = departmentService.updateDepartment(id, newDepartment);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Department> patchDepartment(@PathVariable Long id,
                                                     @RequestBody Map<String, Object> updates) {
        Department patched = departmentService.patchDepartment(id, updates);
        return ResponseEntity.ok(patched);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

   
    @GetMapping("/{id}/employees")
    public ResponseEntity<Map<String, Object>> getDepartmentWithEmployees(
            @PathVariable Long id,
            @RequestParam(value = "sortBy", required = false, defaultValue = "empId") String[] sortByParams,
            @RequestParam(value = "order", required = false) String globalOrder
    ) {
        Department dept = departmentService.getDepartmentById(id);

        List<Sort.Order> orders = new ArrayList<>();
        Arrays.stream(sortByParams)
                .flatMap(s -> Arrays.stream(s.split("\\s*,\\s*")))
                .filter(s -> !s.isBlank())
                .forEach(token -> {
                    String[] parts = token.split("\\s*:\\s*");
                    String field = parts[0].trim();
                    String dir = (parts.length > 1) ? parts[1].trim().toLowerCase() :
                            (globalOrder == null ? "asc" : globalOrder.toLowerCase());
                    orders.add("desc".equals(dir) ? Sort.Order.desc(field) : Sort.Order.asc(field));
                });

        Sort sort = orders.isEmpty() ? Sort.by("empId").ascending() : Sort.by(orders);

        List<Employee> employees = employeeRepo.findByDepartmentDeptId(id, sort);

        Map<String, Object> response = new HashMap<>();
        response.put("department", dept);
        response.put("employees", employees);

        return ResponseEntity.ok(response);
    }
}
