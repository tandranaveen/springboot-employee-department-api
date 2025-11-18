package com.TASK1.restapi.Employee.ServiceImpl;

import com.TASK1.restapi.Department.Repository.DepartmentRepository;
import com.TASK1.restapi.Department.Entity.Department;
import com.TASK1.restapi.Employee.DAO.EmployeeDao;
import com.TASK1.restapi.Employee.Entity.Employee;
import com.TASK1.restapi.Employee.Repository.EmployeeRepository;
import com.TASK1.restapi.Employee.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Stream;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired private EmployeeRepository repo;
    @Autowired private DepartmentRepository deptRepo;

    private final EmployeeDao employeeDao;

    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("empId", "empName", "jobTitle", "salary");

    @Override
    public List<Employee> getAllEmployees(Long deptId, String[] sortByParams, String globalOrder) {

        String field = "empId";
        String order = (globalOrder == null ? "asc" : globalOrder.toLowerCase());

        Stream<String> tokens = Arrays.stream(sortByParams == null ? new String[0] : sortByParams)
                .flatMap(s -> Arrays.stream(s.split("\\s*,\\s*")))
                .filter(s -> !s.isBlank());

        Optional<String> first = tokens.findFirst();
        if (first.isPresent()) {
            String[] parts = first.get().split("\\s*:\\s*");
            String f = parts[0].trim();
            String d = (parts.length > 1) ? parts[1].trim().toLowerCase() : order;

            if (!ALLOWED_SORT_FIELDS.contains(f)) {
                throw new IllegalArgumentException("Cannot sort by unknown field: " + f);
            }
            field = f;
            order = "desc".equals(d) ? "desc" : "asc";
        }

        if (deptId == null) return employeeDao.retiveAllEmployees(field, order);

        deptRepo.findById(deptId)
                .orElseThrow(() -> new NoSuchElementException("Department not found with id: " + deptId));

        return employeeDao.retiveByDepartment(deptId, field, order);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Employee not found with id: " + id));
    }

    @Override
    public Employee addEmployee(Employee employee, Long deptId) {
        if (deptId != null) {
            Department dept = deptRepo.findById(deptId)
                    .orElseThrow(() -> new NoSuchElementException("Department not found with id: " + deptId));
            employee.setDepartment(dept);
        }
        return repo.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee newEmployee) {
        Employee existing = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Employee not found"));

        existing.setEmpName(newEmployee.getEmpName());
        existing.setJobTitle(newEmployee.getJobTitle());
        existing.setSalary(newEmployee.getSalary());

        return repo.save(existing);
    }

    @Override
    public Employee patchEmployee(Long id, Map<String, Object> updates) {
        Employee existing = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Employee not found"));

        if (updates.containsKey("empName")) existing.setEmpName((String) updates.get("empName"));
        if (updates.containsKey("jobTitle")) existing.setJobTitle((String) updates.get("jobTitle"));

        if (updates.containsKey("salary")) {
            Object o = updates.get("salary");
            if (o instanceof Number) {
                existing.setSalary(((Number) o).doubleValue());
            } else {
                try {
                    existing.setSalary(Double.parseDouble(o.toString()));
                } catch (Exception ignored) { }
            }
        }

        return repo.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (!repo.existsById(id)) throw new NoSuchElementException("Employee not found with id: " + id);
        repo.deleteById(id);
    }
}
