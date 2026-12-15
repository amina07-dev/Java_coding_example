
package com.example.JDBCPagination.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import com.example.JDBCPagination.model.Employee;
import com.example.JDBCPagination.service.EmployeeService;

@WebServlet("/EmployeeCreate")
public class EmployeeCreateServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create Service object
    private EmployeeService employeeService = new EmployeeService();


    // GET: Display Employee Form
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Add Employee</title>");

        out.println("<style>");

        out.println("body { font-family: Arial; background: #f4f6f9; margin: 40px; }");
        out.println(".container { width: 450px; margin: auto; background: white; padding: 25px; border-radius: 8px; }");
        out.println("h2 { text-align: center; }");
        out.println("label { display: block; margin-top: 15px; }");
        out.println("input { width: 100%; padding: 10px; margin-top: 5px; box-sizing: border-box; }");
        out.println("button { background: #28a745; color: white; padding: 10px 20px; border: none; margin-top: 20px; cursor: pointer; }");
        out.println(".back { display: inline-block; margin-top: 15px; }");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>Add Employee</h2>");

        // Employee form
        out.println("<form method='post' action='"
                + request.getContextPath()
                + "/EmployeeCreate'>");

        out.println("<label>Employee Name</label>");
        out.println("<input type='text' name='employeeName' required>");

        out.println("<label>Email</label>");
        out.println("<input type='email' name='email'>");

        out.println("<label>City</label>");
        out.println("<input type='text' name='city'>");

        out.println("<label>Salary</label>");
        out.println("<input type='number' name='salary' step='0.01' min='0' required>");

        out.println("<button type='submit'>Save Employee</button>");

        out.println("</form>");

        out.println("<a class='back' href='"
                + request.getContextPath()
                + "/Employee'>Back to Employee List</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }


    // POST: Save Employee Details
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            // Step 1: Get form values
            String employeeName = request.getParameter("employeeName");
            String email = request.getParameter("email");
            String city = request.getParameter("city");
            String salaryValue = request.getParameter("salary");

            // Step 2: Create Employee object
            Employee employee = new Employee();

            employee.setEmployeeName(employeeName);
            employee.setEmail(email);
            employee.setCity(city);
            employee.setSalary(Double.parseDouble(salaryValue));

            // Step 3: Call Service method
            boolean isSaved = employeeService.saveEmployee(employee);

            // Step 4: Check result
            if (isSaved) {

                // Redirect to Employee List
                response.sendRedirect(
                        request.getContextPath() + "/Employee"
                );

            } else {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Unable to save employee"
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Please enter a valid salary"
            );

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );
        }
    }
}
