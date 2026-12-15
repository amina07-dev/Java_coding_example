
package com.example.JDBCPagination.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.example.JDBCPagination.model.Employee;
import com.example.JDBCPagination.service.EmployeeService;

@WebServlet("/Employee")
public class EmployeePaginationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Default records per page
    private static final int PAGE_SIZE = 5;

    // Create Service object
    private EmployeeService employeeService = new EmployeeService();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Step 1: Get current page number
        int currentPage = 1;

        try {
            String pageParameter = request.getParameter("page");

            if (pageParameter != null) {
                currentPage = Integer.parseInt(pageParameter);
            }

        } catch (NumberFormatException e) {
            currentPage = 1;
        }

        if (currentPage < 1) {
            currentPage = 1;
        }

        try {

            // Step 2: Get total employee records
            int totalRecords = employeeService.getTotalRecords();

            // Step 3: Calculate total pages
            int totalPages = employeeService.getTotalPages(
                    totalRecords, PAGE_SIZE
            );

            // Step 4: Validate current page
            if (totalPages > 0 && currentPage > totalPages) {
                currentPage = totalPages;
            }

            if (totalPages == 0) {
                currentPage = 1;
            }

            // Step 5: Get employees for current page
            List<Employee> employees = employeeService.getEmployees(
                    currentPage, PAGE_SIZE
            );

            // Step 6: Generate HTML response
            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Employee Management</title>");

            out.println("<style>");

            out.println("body { font-family: Arial; margin: 30px; background: #f4f6f9; }");
            out.println("h2 { color: #333; }");
            out.println("table { border-collapse: collapse; width: 100%; background: white; }");
            out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }");
            out.println("th { background-color: #333; color: white; }");
            out.println("tr:hover { background-color: #f1f1f1; }");

            out.println(".btn { padding: 7px 12px; text-decoration: none; border-radius: 4px; color: white; display: inline-block; margin: 2px; }");
            out.println(".add { background: #28a745; }");
            out.println(".view { background: #17a2b8; }");
            out.println(".edit { background: #007bff; }");
            out.println(".delete { background: #dc3545; border: none; cursor: pointer; }");

            out.println(".pagination { margin-top: 20px; }");
            out.println(".pagination a { padding: 8px 12px; margin: 3px; text-decoration: none; border: 1px solid #333; color: #333; }");
            out.println(".active { background: #333; color: white !important; }");

            out.println("</style>");

            out.println("</head>");
            out.println("<body>");

            // Employee heading
            out.println("<h2>Employee Management System</h2>");

            // Total records
            out.println("<p>Total Records: " + totalRecords + "</p>");

            out.println("<p>Current Page: " + currentPage + " / " + totalPages + "</p>");

            // Add Employee button
            out.println("<a href='" + request.getContextPath()
                    + "/EmployeeCreate' class='btn add'>+ Add Employee</a>");

            out.println("<br><br>");

            // Step 7: Employee table
            out.println("<table>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>City</th>");
            out.println("<th>Salary</th>");
            out.println("<th>Actions</th>");
            out.println("</tr>");

            // Display employee records
            for (Employee employee : employees) {

                out.println("<tr>");

                out.println("<td>" + employee.getEmployeeId() + "</td>");

                out.println("<td>" + escapeHtml(employee.getEmployeeName()) + "</td>");

                out.println("<td>" + escapeHtml(employee.getEmail()) + "</td>");

                out.println("<td>" + escapeHtml(employee.getCity()) + "</td>");

                out.println("<td>" + employee.getSalary() + "</td>");

                out.println("<td>");

                // View button
                out.println("<a class='btn view' href='"
                        + request.getContextPath()
                        + "/EmployeeDetails?id="
                        + employee.getEmployeeId()
                        + "'>View</a>");

                // Edit button
                out.println("<a class='btn edit' href='"
                        + request.getContextPath()
                        + "/EmployeeEdit?id="
                        + employee.getEmployeeId()
                        + "'>Edit</a>");

                // Delete form (POST request)
                out.println("<form method='post' action='"
                        + request.getContextPath()
                        + "/EmployeeDelete' style='display:inline;' "
                        + "onsubmit=\"return confirm('Are you sure you want to delete this employee?');\">");

                out.println("<input type='hidden' name='employeeId' value='"
                        + employee.getEmployeeId() + "'>");

                out.println("<button type='submit' class='btn delete'>Delete</button>");

                out.println("</form>");

                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            // Step 8: Pagination
            out.println("<div class='pagination'>");

            String baseURL = request.getContextPath() + "/Employee";

            // Previous button
            if (currentPage > 1) {

                out.println("<a href='" + baseURL + "?page="
                        + (currentPage - 1) + "'>Previous</a>");
            }

            // Page numbers
            for (int i = 1; i <= totalPages; i++) {

                if (i == currentPage) {

                    out.println("<a class='active' href='" + baseURL
                            + "?page=" + i + "'>" + i + "</a>");

                } else {

                    out.println("<a href='" + baseURL
                            + "?page=" + i + "'>" + i + "</a>");
                }
            }

            // Next button
            if (currentPage < totalPages) {

                out.println("<a href='" + baseURL + "?page="
                        + (currentPage + 1) + "'>Next</a>");
            }

            out.println("</div>");

            // Back to home
            out.println("<br><br>");

            out.println("<a href='" + request.getContextPath()
                    + "/indexJDBCPag.html'>Back to Home</a>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to fetch employee records"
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
