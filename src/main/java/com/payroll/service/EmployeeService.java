package com.payroll.service;

import com.payroll.entity.Employee;
import java.util.List;

public interface EmployeeService {

    // Create
    void createEmployee(Employee employee);

    // Read
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByDepartment(String department);

    // Update
    void updateEmployee(Employee employee);

    // Delete
    void deleteEmployee(Long id);
}

