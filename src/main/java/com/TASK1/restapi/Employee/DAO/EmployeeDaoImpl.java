package com.TASK1.restapi.Employee.DAO;

import com.TASK1.restapi.Employee.Entity.Employee;
import jakarta.persistence.*;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EmployeeDaoImpl implements EmployeeDao {

    private final EntityManagerFactory emf;

    public EmployeeDaoImpl(EntityManagerFactory emf) {
        this.emf = emf;
    }

    private EntityManager em() { return emf.createEntityManager(); }

    @Override
    public List<Employee> retiveAllEmployees() {
        EntityManager em = em();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
            Root<Employee> root = cq.from(Employee.class);
            cq.select(root);
            return em.createQuery(cq).getResultList();
        } finally { em.close(); }
    }

    @Override
    public Optional<Employee> retriveEmployee(Long id) {
        EntityManager em = em();
        try { return Optional.ofNullable(em.find(Employee.class, id)); }
        finally { em.close(); }
    }

    @Override
    public List<Employee> retiveAllEmployees(String column, String order) {
        EntityManager em = em();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
            Root<Employee> root = cq.from(Employee.class);
            cq.select(root);

            try {
                Path<?> path = root.get(column);
                cq.orderBy("desc".equalsIgnoreCase(order) ? cb.desc(path) : cb.asc(path));
            } catch (IllegalArgumentException ex) {
                cq.orderBy(cb.asc(root.get("empId")));
            }

            return em.createQuery(cq).getResultList();
        } finally { em.close(); }
    }

    @Override
    public List<Employee> retiveByDepartment(Long deptId) {
        EntityManager em = em();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
            Root<Employee> root = cq.from(Employee.class);
            cq.select(root).where(cb.equal(root.get("department").get("deptId"), deptId));
            return em.createQuery(cq).getResultList();
        } finally { em.close(); }
    }

    @Override
    public List<Employee> retiveByDepartment(Long deptId, String column, String order) {
        EntityManager em = em();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
            Root<Employee> root = cq.from(Employee.class);
            cq.select(root).where(cb.equal(root.get("department").get("deptId"), deptId));

            try {
                Path<?> path = root.get(column);
                cq.orderBy("desc".equalsIgnoreCase(order) ? cb.desc(path) : cb.asc(path));
            } catch (IllegalArgumentException ex) {
                cq.orderBy(cb.asc(root.get("empId")));
            }

            return em.createQuery(cq).getResultList();
        } finally { em.close(); }
    }
}
