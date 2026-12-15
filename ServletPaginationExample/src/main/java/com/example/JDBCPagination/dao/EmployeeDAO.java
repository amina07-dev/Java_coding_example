
package com.example.JDBCPagination.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.JDBCPagination.config.DBConnection;
import com.example.JDBCPagination.model.Employee;

public class EmployeeDAO {

    // 1. Insert Employee
    public boolean saveEmployee(Employee employee) {

        String sql = "INSERT INTO employees "
                   + "(EmployeeName, Email, City, Salary) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getCity());
            ps.setDouble(4, employee.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // 2. Get All Employees with Pagination
    public List<Employee> getAllEmployees(int offset, int pageSize) {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees "
                   + "ORDER BY EmployeeId "
                   + "LIMIT ? OFFSET ?";

        try (Connection con = DBConnection.getConnection();
        		
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pageSize);
            ps.setInt(2, offset);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Employee employee = new Employee();

                    employee.setEmployeeId(rs.getInt("EmployeeId"));
                    employee.setEmployeeName(rs.getString("EmployeeName"));
                    employee.setEmail(rs.getString("Email"));
                    employee.setCity(rs.getString("City"));
                    employee.setSalary(rs.getDouble("Salary"));

                    employees.add(employee);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }


    // 3. Get Employee By ID
    public Employee getEmployeeById(int employeeId) {

        String sql = "SELECT * FROM Employees WHERE EmployeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Employee employee = new Employee();

                    employee.setEmployeeId(rs.getInt("EmployeeId"));
                    employee.setEmployeeName(rs.getString("EmployeeName"));
                    employee.setEmail(rs.getString("Email"));
                    employee.setCity(rs.getString("City"));
                    employee.setSalary(rs.getDouble("Salary"));

                    return employee;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    // 4. Update Employee
    public boolean updateEmployee(Employee employee) {

        String sql = "UPDATE Employees SET "
                   + "EmployeeName = ?, Email = ?, City = ?, Salary = ? "
                   + "WHERE EmployeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getCity());
            ps.setDouble(4, employee.getSalary());
            ps.setInt(5, employee.getEmployeeId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // 5. Delete Employee
    public boolean deleteEmployee(int employeeId) {

        String sql = "DELETE FROM Employees WHERE EmployeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    // 6. Get Total Employee Count
    public int getTotalRecords() {

        String sql = "SELECT COUNT(*) FROM Employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }


    // 7. Search Employees with Pagination
    public List<Employee> searchEmployees(
            String search, int offset, int pageSize) {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM Employees "
                   + "WHERE EmployeeName LIKE ? OR Email LIKE ? "
                   + "ORDER BY EmployeeId "
                   + "LIMIT ? OFFSET ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String searchValue = "%" + search + "%";

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);
            ps.setInt(3, pageSize);
            ps.setInt(4, offset);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Employee employee = new Employee();

                    employee.setEmployeeId(rs.getInt("EmployeeId"));
                    employee.setEmployeeName(rs.getString("EmployeeName"));
                    employee.setEmail(rs.getString("Email"));
                    employee.setCity(rs.getString("City"));
                    employee.setSalary(rs.getDouble("Salary"));

                    employees.add(employee);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }

}
