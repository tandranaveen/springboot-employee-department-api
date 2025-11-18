package com.TASK1.restapi.Employee.Entity;

import com.TASK1.restapi.Department.Entity.Department;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq_gen")
    @SequenceGenerator(name = "emp_seq_gen", sequenceName = "EMP_SEQ", allocationSize = 1)
    @Column(name = "EMP_ID")
    private Long empId;

    @Column(name = "EMP_NAME")
    private String empName;

    @Column(name = "JOB_TITLE")
    private String jobTitle;

    @Column(name = "SALARY")
    private double salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEPT_ID")
    private Department department;

    public Employee() { }

    public Employee(Long empId, String empName, String jobTitle, double salary, Department department) {
        this.empId = empId;
        this.empName = empName;
        this.jobTitle = jobTitle;
        this.salary = salary;
        this.department = department;
    }

    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    @Override
    public String toString() {
        Long dId = (department != null) ? department.getDeptId() : null;
        return "Employee [empId=" + empId + ", empName=" + empName +
                ", jobTitle=" + jobTitle + ", salary=" + salary +
                ", deptId=" + dId + "]";
    }
}
