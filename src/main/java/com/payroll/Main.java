package com.payroll;

import com.payroll.config.AppConfig;
import com.payroll.entity.Employee;
import com.payroll.service.EmployeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Initialize Spring Context
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Get EmployeeService bean
        EmployeeService employeeService = context.getBean(EmployeeService.class);

        try {
            // CREATE - Add new employees
            System.out.println("\n=== CREATE Operations ===");
            Employee emp1 = new Employee(
                    "John", "Doe", "john.doe@company.com", "123-456-7890",
                    LocalDate.of(2023, 1, 15), "Software Engineer",
                    new BigDecimal("75000.00"), "IT"
            );
            employeeService.createEmployee(emp1);
            System.out.println("Created: " + emp1);

            Employee emp2 = new Employee(
                    "Jane", "Smith", "jane.smith@company.com", "123-456-7891",
                    LocalDate.of(2023, 3, 20), "Senior Developer",
                    new BigDecimal("95000.00"), "IT"
            );
            employeeService.createEmployee(emp2);
            System.out.println("Created: " + emp2);

            Employee emp3 = new Employee(
                    "Bob", "Johnson", "bob.johnson@company.com", "123-456-7892",
                    LocalDate.of(2023, 2, 10), "HR Manager",
                    new BigDecimal("65000.00"), "HR"
            );
            employeeService.createEmployee(emp3);
            System.out.println("Created: " + emp3);

            // READ - Get all employees
            System.out.println("\n=== READ All Employees ===");
            List<Employee> allEmployees = employeeService.getAllEmployees();
            allEmployees.forEach(System.out::println);

            // READ - Get employee by ID
            System.out.println("\n=== READ Employee by ID ===");
            Employee foundEmployee = employeeService.getEmployeeById(1L);
            if (foundEmployee != null) {
                System.out.println("Found: " + foundEmployee);
            }

            // READ - Get employees by department
            System.out.println("\n=== READ Employees by Department (IT) ===");
            List<Employee> itEmployees = employeeService.getEmployeesByDepartment("IT");
            itEmployees.forEach(System.out::println);

            // UPDATE - Update an employee
            System.out.println("\n=== UPDATE Employee ===");
            if (foundEmployee != null) {
                foundEmployee.setSalary(new BigDecimal("80000.00"));
                foundEmployee.setJobTitle("Senior Software Engineer");
                employeeService.updateEmployee(foundEmployee);
                System.out.println("Updated: " + foundEmployee);
            }

            // READ - Verify update
            System.out.println("\n=== Verify UPDATE ===");
            Employee updatedEmployee = employeeService.getEmployeeById(1L);
            if (updatedEmployee != null) {
                System.out.println("After Update: " + updatedEmployee);
            }

            // DELETE - Delete an employee
            System.out.println("\n=== DELETE Employee ===");
            employeeService.deleteEmployee(3L);
            System.out.println("Deleted employee with ID: 3");

            // READ - Get all employees after deletion
            System.out.println("\n=== READ All Employees After Deletion ===");
            List<Employee> remainingEmployees = employeeService.getAllEmployees();
            remainingEmployees.forEach(System.out::println);

            System.out.println("\n=== CRUD Operations Completed Successfully ===");

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close the context
            context.close();
        }
    }
}

