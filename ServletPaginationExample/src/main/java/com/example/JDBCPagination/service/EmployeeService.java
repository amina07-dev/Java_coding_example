
package com.example.JDBCPagination.service;

import java.util.List;

import com.example.JDBCPagination.dao.EmployeeDAO;
import com.example.JDBCPagination.model.Employee;

public class EmployeeService {

    // Create DAO object
    private EmployeeDAO employeeDAO = new EmployeeDAO();


    // 1. Save Employee
    public boolean saveEmployee(Employee employee) {

        // Basic validation
        if (employee == null ||
            employee.getEmployeeName() == null ||
            employee.getEmployeeName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Employee name is required"
            );
        }

        return employeeDAO.saveEmployee(employee);
    }


    // 2. Get Total Employee Records
    public int getTotalRecords() {

        return employeeDAO.getTotalRecords();
    }


    // 3. Calculate Total Pages
    public int getTotalPages(int totalRecords, int pageSize) {

        if (pageSize <= 0) {
            throw new IllegalArgumentException(
                "Page size must be greater than zero"
            );
        }

        return (int) Math.ceil(
            (double) totalRecords / pageSize
        );
    }


    // 4. Get Employees According to Current Page
    public List<Employee> getEmployees(
            int currentPage, int pageSize) {

        if (currentPage < 1 || pageSize <= 0) {
            throw new IllegalArgumentException(
                "Invalid pagination values"
            );
        }

        // Calculate OFFSET
        int offset = (currentPage - 1) * pageSize;

        // Call DAO method
        return employeeDAO.getAllEmployees(offset, pageSize);
    }


    // 5. Get Employee By ID
    public Employee getEmployeeById(int employeeId) {

        if (employeeId <= 0) {
            throw new IllegalArgumentException(
                "Invalid Employee ID"
            );
        }

        return employeeDAO.getEmployeeById(employeeId);
    }


    // 6. Update Employee
    public boolean updateEmployee(Employee employee) {

        if (employee == null || employee.getEmployeeId() <= 0) {
            throw new IllegalArgumentException(
                "Invalid employee details"
            );
        }

        if (employee.getEmployeeName() == null ||
            employee.getEmployeeName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Employee name is required"
            );
        }

        return employeeDAO.updateEmployee(employee);
    }


    // 7. Delete Employee
    public boolean deleteEmployee(int employeeId) {

        if (employeeId <= 0) {
            throw new IllegalArgumentException(
                "Invalid Employee ID"
            );
        }

        return employeeDAO.deleteEmployee(employeeId);
    }


    // 8. Search Employees with Pagination
    public List<Employee> searchEmployees(
            String search, int currentPage, int pageSize) {

        if (currentPage < 1 || pageSize <= 0) {
            throw new IllegalArgumentException(
                "Invalid pagination values"
            );
        }

        if (search == null) {
            search = "";
        }

        int offset = (currentPage - 1) * pageSize;

        return employeeDAO.searchEmployees(
            search.trim(), offset, pageSize
        );
    }

}
