package com.payroll.dao;

import com.payroll.entity.Employee;
import java.util.List;

public interface EmployeeDAO {

    // Create
    void save(Employee employee);

    // Read
    Employee findById(Long id);
    List<Employee> findAll();
    List<Employee> findByDepartment(String department);

    // Update
    void update(Employee employee);

    // Delete
    void delete(Long id);
    void deleteEmployee(Employee employee);
}

