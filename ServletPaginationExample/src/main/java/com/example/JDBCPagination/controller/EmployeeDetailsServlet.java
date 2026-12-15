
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

@WebServlet("/EmployeeDetails")
public class EmployeeDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create Service object
    private EmployeeService employeeService = new EmployeeService();


    // GET: Display Employee Details
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Step 1: Get Employee ID from URL
        String idParameter = request.getParameter("id");

        // Step 2: Validate Employee ID
        int employeeId;

        try {

            employeeId = Integer.parseInt(idParameter);

            if (employeeId <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Employee ID"
            );

            return;
        }


        // Step 3: Fetch Employee using Service
        Employee employee = employeeService.getEmployeeById(employeeId);

        // Step 4: Check Employee exists
        if (employee == null) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Employee not found"
            );

            return;
        }


        // Step 5: Generate HTML response
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<title>Employee Details</title>");

        out.println("<style>");

        out.println("body { font-family: Arial; background: #f4f6f9; margin: 40px; }");

        out.println(".container { width: 450px; margin: auto; background: white; padding: 25px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");

        out.println("h2 { text-align: center; color: #333; }");

        out.println(".details { margin-top: 20px; }");

        out.println(".details p { padding: 10px; border-bottom: 1px solid #ddd; }");

        out.println(".label { font-weight: bold; display: inline-block; width: 130px; }");

        out.println(".back { display: inline-block; margin-top: 20px; background: #007bff; color: white; padding: 10px 15px; text-decoration: none; border-radius: 5px; }");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>Employee Details</h2>");

        out.println("<div class='details'>");

        out.println("<p><span class='label'>Employee ID:</span>"
                + employee.getEmployeeId() + "</p>");

        out.println("<p><span class='label'>Name:</span>"
                + escapeHtml(employee.getEmployeeName()) + "</p>");

        out.println("<p><span class='label'>Email:</span>"
                + escapeHtml(employee.getEmail()) + "</p>");

        out.println("<p><span class='label'>City:</span>"
                + escapeHtml(employee.getCity()) + "</p>");

        out.println("<p><span class='label'>Salary:</span>"
                + employee.getSalary() + "</p>");

        out.println("</div>");

        // Back to employee list
        out.println("<a class='back' href='"
                + request.getContextPath()
                + "/Employee'>Back to Employee List</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }


    // Prevent HTML injection
    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

}
