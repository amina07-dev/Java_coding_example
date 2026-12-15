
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

@WebServlet("/EmployeeEdit")
public class EmployeeEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create Service object
    private EmployeeService employeeService = new EmployeeService();


    // GET: Fetch Employee and Display Edit Form
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Step 1: Get Employee ID from URL
        int employeeId;

        try {

            employeeId = Integer.parseInt(request.getParameter("id"));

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


        // Step 2: Fetch Employee details
        Employee employee = employeeService.getEmployeeById(employeeId);

        // Step 3: Check Employee exists
        if (employee == null) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Employee not found"
            );

            return;
        }


        // Step 4: Generate Edit Form
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<title>Edit Employee</title>");

        out.println("<style>");

        out.println("body { font-family: Arial; background: #f4f6f9; margin: 40px; }");

        out.println(".container { width: 450px; margin: auto; background: white; padding: 25px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");

        out.println("h2 { text-align: center; color: #333; }");

        out.println("label { display: block; margin-top: 15px; }");

        out.println("input { width: 100%; padding: 10px; margin-top: 5px; box-sizing: border-box; }");

        out.println("button { background: #007bff; color: white; padding: 10px 20px; border: none; margin-top: 20px; cursor: pointer; }");

        out.println(".back { display: inline-block; margin-top: 15px; }");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>Edit Employee</h2>");

        // Step 5: Edit form
        out.println("<form method='post' action='"
                + request.getContextPath()
                + "/EmployeeEdit'>");

        // Hidden Employee ID
        out.println("<input type='hidden' name='employeeId' value='"
                + employee.getEmployeeId() + "'>");

        out.println("<label>Employee Name</label>");

        out.println("<input type='text' name='employeeName' value='"
                + escapeHtml(employee.getEmployeeName()) + "' required>");

        out.println("<label>Email</label>");

        out.println("<input type='email' name='email' value='"
                + escapeHtml(employee.getEmail()) + "'>");

        out.println("<label>City</label>");

        out.println("<input type='text' name='city' value='"
                + escapeHtml(employee.getCity()) + "'>");

        out.println("<label>Salary</label>");

        out.println("<input type='number' name='salary' step='0.01' min='0' value='"
                + employee.getSalary() + "' required>");

        out.println("<button type='submit'>Update Employee</button>");

        out.println("</form>");

        out.println("<a class='back' href='"
                + request.getContextPath()
                + "/Employee'>Back to Employee List</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }


    // POST: Update Employee Details
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            // Step 1: Get updated form values
            int employeeId = Integer.parseInt(
                    request.getParameter("employeeId")
            );

            String employeeName = request.getParameter("employeeName");

            String email = request.getParameter("email");

            String city = request.getParameter("city");

            double salary = Double.parseDouble(
                    request.getParameter("salary")
            );


            // Step 2: Create Employee object
            Employee employee = new Employee();

            employee.setEmployeeId(employeeId);
            employee.setEmployeeName(employeeName);
            employee.setEmail(email);
            employee.setCity(city);
            employee.setSalary(salary);


            // Step 3: Call Service method
            boolean isUpdated = employeeService.updateEmployee(employee);


            // Step 4: Check update result
            if (isUpdated) {

                // Redirect to Employee List
                response.sendRedirect(
                        request.getContextPath() + "/Employee"
                );

            } else {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Employee not found or update failed"
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Please enter valid employee ID and salary"
            );

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );
        }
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
