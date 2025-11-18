package com.TASK1.restapi.Department.ServiceImpl;

import com.TASK1.restapi.Department.Repository.DepartmentRepository;
import com.TASK1.restapi.Department.Entity.Department;
import com.TASK1.restapi.Department.Service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentServiceImpl(DepartmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Department not found with id: " + id));
    }

    @Override
    public Department addDepartment(Department department) {
        
        return repo.save(department);
    }
    

    @Override
    public Department updateDepartment(Long id, Department newDepartment) {
        Department existing = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Department not found with id: " + id));

        
        existing.setDeptName(newDepartment.getDeptName());
        return repo.save(existing);
    }

    @Override
    public Department patchDepartment(Long id, Map<String, Object> updates) {
        Department existing = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Department not found with id: " + id));

        if (updates.containsKey("deptName")) {
            Object v = updates.get("deptName");
            existing.setDeptName(v != null ? v.toString().trim() : null);
        }

        return repo.save(existing);
    }

    @Override
    public void deleteDepartment(Long id) {
        if (!repo.existsById(id)) {
            throw new NoSuchElementException("Department not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
