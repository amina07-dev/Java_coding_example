
package com.example.JDBCPagination.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.example.JDBCPagination.service.EmployeeService;

@WebServlet("/EmployeeDelete")
public class EmployeeDeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create Service object
    private EmployeeService employeeService = new EmployeeService();


    // POST: Delete Employee
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Get Employee ID from request
        String idParameter = request.getParameter("employeeId");

        try {

            // Step 2: Convert ID into integer
            int employeeId = Integer.parseInt(idParameter);

            // Step 3: Validate Employee ID
            if (employeeId <= 0) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid Employee ID"
                );

                return;
            }

            // Step 4: Call Service method
            boolean isDeleted =
                    employeeService.deleteEmployee(employeeId);

            // Step 5: Check deletion result
            if (isDeleted) {

                // Step 6: Redirect to Employee List
                response.sendRedirect(
                        request.getContextPath() + "/Employee"
                );

            } else {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Employee not found or deletion failed"
                );
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid Employee ID"
            );

        } catch (IllegalArgumentException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage()
            );
        }
    }

}
