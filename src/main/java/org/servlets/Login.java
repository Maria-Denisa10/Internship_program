package org.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "Login", value = "/Login")
public class Login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getUserPrincipal() != null) {
            if (request.isUserInRole("DEPARTAMENT")) {
                response.sendRedirect(request.getContextPath() + "/JobApprovalServlet");
            } else {
                response.sendRedirect(request.getContextPath() + "/JobServlet");
            }
        } else {
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String emailInput = request.getParameter("email");
        String pass = request.getParameter("password");

        try {
            request.login(emailInput, pass);

            if (request.isUserInRole("DEPARTAMENT")) {
                response.sendRedirect(request.getContextPath() + "/JobApprovalServlet");
            } else {
                response.sendRedirect(request.getContextPath() + "/JobServlet");
            }

        } catch (ServletException e) {
            request.setAttribute("error", "Email sau parolă incorectă");
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(request, response);
        }
    }
}